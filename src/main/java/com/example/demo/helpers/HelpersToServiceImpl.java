package com.example.demo.helpers;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HelpersToServiceImpl implements HelpersToService {

    @Override
    public List<Integer> changeStrToIntIds(List<String> ids) {
        return ids.stream().map(Integer::parseInt).collect(Collectors.toList());
    }
}

