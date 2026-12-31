package com.todo.app.DaoImpl;

import com.todo.app.Dao.TaskDao;
import com.todo.app.Entity.Task;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskDaoImpl implements TaskDao {

    @Autowired
    EntityManager entityManager;

    @Override
    public Page<Task> findTasksPaginated(int page, int size) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        System.out.println( "1" );

        // 1. Build the query
        CriteriaQuery<Task> cq = cb.createQuery(Task.class);
        Root<Task> root = cq.from(Task.class);
        cq.select(root);
//        select multiple colums
//        cq.select(cb.construct(
//                TaskDto.class,
//                root.get("id"),
//                root.get("task"),
//                root.get("completed")
//        ));

        // 2. Build the paginated query
        TypedQuery<Task> query = entityManager.createQuery(cq);
        query.setFirstResult(page*size);
        query.setMaxResults(size);

        // 3. Count total elements
        List<Task> taskList = query.getResultList();
        for(Task t:taskList){
            System.out.println("result     "+ t.toString());
        }
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        countQuery.select(cb.count(countQuery.from(Task.class)));
        Long totalElements = entityManager.createQuery(countQuery).getSingleResult();

        // 4. Return as PageImpl
        Pageable pageable = PageRequest.of(page, size);
        return  new PageImpl<>(taskList, pageable, totalElements);

    }
}