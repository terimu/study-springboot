package com.example.demo.service;

import com.example.demo.entity.Member;
import com.example.demo.repository.HomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class HomeServiceImpl implements HomeService{
    public HomeServiceImpl(){
        System.out.println("HomeServiceImpl");
    }

    @Autowired
    private HomeRepository homeRepository;

    @Override
    public List<Member> memberList(){
        return homeRepository.findAll();
    }
}
