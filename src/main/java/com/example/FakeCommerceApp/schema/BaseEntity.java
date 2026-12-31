package com.example.FakeCommerceApp.schema;


import aQute.bnd.annotation.jpms.MainClass;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass // it ensures that we are not going to create a table for  a particular class
// the class is used only for inheritance
public class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto increment for mysql
    private long id;
}
