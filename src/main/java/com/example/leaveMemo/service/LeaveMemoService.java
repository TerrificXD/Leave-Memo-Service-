package com.example.leaveMemo.service;

import com.example.leaveMemo.dto.LeaveMemoDto;
import com.example.leaveMemo.enums.LeaveMemoType;



import java.util.List;

public interface LeaveMemoService {

    LeaveMemoDto createLeaveMemo(LeaveMemoDto leaveMemoDto);

    LeaveMemoDto getLeaveMemoByType(String memoType);

    LeaveMemoDto updateLeaveMemo(Long id, LeaveMemoDto leaveMemoDto);

}
