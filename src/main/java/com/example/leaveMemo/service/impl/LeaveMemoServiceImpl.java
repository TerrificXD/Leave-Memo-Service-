package com.example.leaveMemo.service.impl;

import com.example.leaveMemo.dto.LeaveMemoDto;
import com.example.leaveMemo.entity.LeaveMemo;
import com.example.leaveMemo.enums.LeaveMemoType;
import com.example.leaveMemo.exception.ResourceNotFoundException;
import com.example.leaveMemo.repository.LeaveMemoRepository;
import com.example.leaveMemo.service.LeaveMemoService;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
public class LeaveMemoServiceImpl implements LeaveMemoService {

    private final LeaveMemoRepository leaveMemoRepository;
    private final ModelMapper modelMapper;

    public LeaveMemoServiceImpl(LeaveMemoRepository leaveMemoRepository, ModelMapper modelMapper) {
        this.leaveMemoRepository = leaveMemoRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public LeaveMemoDto createLeaveMemo(LeaveMemoDto leaveMemoDto) {

        LeaveMemoType leaveMemo = LeaveMemoType.formType(leaveMemoDto.getMemoType());

        if(leaveMemo == null){
            throw new IllegalArgumentException("Invalid memo type: " + leaveMemoDto.getMemoType());
        }

        if(leaveMemoRepository.findByMemoType(leaveMemo).isPresent()){
            throw new IllegalArgumentException("LeaveMemo already exists: " + leaveMemoDto.getMemoType());
        }

        LeaveMemo memo = modelMapper.map(leaveMemoDto, LeaveMemo.class);
        memo.setMemoType(leaveMemo);

        memo.setLeaveMemoTemplate(leaveMemoDto.getLeaveMemoTemplate());

        LeaveMemo saved = leaveMemoRepository.save(memo);

        return modelMapper.map(saved, LeaveMemoDto.class);
    }

    @Override
    public LeaveMemoDto getLeaveMemoByType(String memoType) {

        LeaveMemoType leaveMemo = LeaveMemoType.formType(memoType);

        if(leaveMemo == null){
            throw new IllegalArgumentException("Invalid memo type: " + memoType);
        }
        LeaveMemo memo = leaveMemoRepository.findByMemoType(leaveMemo)
                .orElseThrow(() -> new ResourceNotFoundException("Leave Memo not found for type: " + memoType));

        return modelMapper.map(memo, LeaveMemoDto.class);
    }


    @Override
    public LeaveMemoDto updateLeaveMemo(Long id, LeaveMemoDto leaveMemoDto) {
        LeaveMemo memo = leaveMemoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave Memo not found with id: " + id));

        memo.setMemoType(LeaveMemoType.formType(leaveMemoDto.getMemoType()));
        memo.setLeaveMemoTemplate(leaveMemoDto.getLeaveMemoTemplate());

        LeaveMemo updatedMemo = leaveMemoRepository.save(memo);
        return modelMapper.map(updatedMemo, LeaveMemoDto.class);
    }
}

