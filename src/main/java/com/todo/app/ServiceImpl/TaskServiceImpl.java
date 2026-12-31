package com.todo.app.ServiceImpl;

import com.todo.app.Dao.TaskDao;
import com.todo.app.Dto.TaskDto;
import com.todo.app.Entity.SuccessResponse;
import com.todo.app.Entity.Task;
import com.todo.app.Repository.TaskRepository;
import com.todo.app.Service.TaskService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {


        @Autowired
        TaskRepository taskRepository ;

        @Autowired
        private ModelMapper modelMapper;

        @Autowired
        TaskDao taskDao;

        @Override
        @Transactional
        public SuccessResponse<Task> createTask(Task task) {
            System.out.println(" task ==== " + task.toString());
            Optional<Task> existingTask = taskRepository.findByTask(task.getTask());
            if (existingTask.isPresent()) {
                return new SuccessResponse<>(HttpStatus.BAD_REQUEST.value(),  "Task already exists", null);
            }else{
                Task newTask = taskRepository.save(task);
                return new SuccessResponse<>(HttpStatus.CREATED.value(), "Task created successfully", newTask);
            }
        }

        @Override
        @Transactional
        @CachePut(value="task", key="#id")
        public SuccessResponse<Task> update(Long id,Task task) {
            Optional<Task> getTaskById = taskRepository.findById(id);
            if(getTaskById.isPresent()) {
//            getTaskById.get().setTask(task.getTask());
                Optional.ofNullable(task.getTask())
                        .ifPresent(getTaskById.get()::setTask);

                Optional.ofNullable(task.getCompleted())
                        .ifPresent(getTaskById.get()::setCompleted);

                Task updateTask = taskRepository.save(getTaskById.get());

                return  new SuccessResponse<>(HttpStatus.OK.value(),"Task is updated",updateTask);
            }
            else{
                return new SuccessResponse<>(HttpStatus.NOT_FOUND.value(),"Task is not found",null);
            }
        }



        @Override
        public SuccessResponse<Page<Task>> pageable(int page, int size) {
            System.out.println("2");
            Page<Task> pageTasks = taskDao.findTasksPaginated(page,size);

//        Sorting pageable
//        Pageable pageable = PageRequest.of(page, size, Sort.by("task").ascending());

            if (pageTasks.isEmpty()){
                return new SuccessResponse<>(HttpStatus.NOT_FOUND.value(), "No tasks found",null);
            }
            else {
                return new SuccessResponse<>(HttpStatus.OK.value(), "Tasks fetch successfully",pageTasks);
            }


        }


        @Override
        @Cacheable(value = "task")
        public SuccessResponse<List<TaskDto>> getAll() {
            List<Task> existingTasks = taskRepository.findAll();

            List<TaskDto> taskDtos = existingTasks.stream()
                    .map(task -> modelMapper.map(task, TaskDto.class))
                    .toList();


            if (existingTasks.isEmpty()) {
                return new SuccessResponse<>(HttpStatus.NO_CONTENT.value(), "No tasks found", null);
            }else {
                return new SuccessResponse<>(HttpStatus.OK.value(), "Tasks extracted successfully", taskDtos);
            }
        }

        @Override
        @Cacheable(value= "task", key = "#id" )
        public SuccessResponse<TaskDto> getById( Long id) {
            Optional<Task> existingTask = taskRepository.findById(id);

            TaskDto taskDto = modelMapper.map(existingTask.get(),TaskDto.class);

            return existingTask.map(task -> new SuccessResponse<>(HttpStatus.OK.value(), "Task extracted successfully",
                    taskDto)).orElseGet(() -> new SuccessResponse<>(HttpStatus.NO_CONTENT.value(), "No tasks found", null));
        }



}
