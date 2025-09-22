package org.mybatiscrud.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.mybatiscrud.model.User;


import java.util.List;

@Mapper
public interface UserMapper {

    User findById ( Long id );

    List<User> findAll ();

    void insert ( User user );

    void update ( User user );

    void delete ( Long id );


}
