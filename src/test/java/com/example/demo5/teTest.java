package com.example.demo5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class teTest {
    private te tongDaySoLe = new te();

    //Mảng null
    @Test
    void test_NullArray(){
        int[] arr = null;
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, ()->{
            tongDaySoLe.tongSoLe(arr);
        });
    }

    //Mảng rỗng
    @Test
    void test_EmptyArray(){
        int[] arr = {};
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, ()->{
            tongDaySoLe.tongSoLe(arr);
        });
    }

    //Mảng toàn số chẵn
    @Test
    void test_MangToanSoChan(){
        int[] arr = {2, 4, 6};
        assertEquals(0, tongDaySoLe.tongSoLe(arr));
    }

    //Mảng toàn số lẻ
    @Test
    void test_MangToanSoLe(){
        int[] arr = {1, 3, 5};
        assertEquals(9, tongDaySoLe.tongSoLe(arr));
    }

    //Mảng lẫn chẵn lẻ
    @Test
    void test_MixChanLe(){
        int[] arr = {1, 2, 3, 4};
        assertEquals(4, tongDaySoLe.tongSoLe(arr));
    }

    //===Kiểm thử biên
    @Test
    void test_1PhanTuLe(){
        int[] arr = {13};
        assertEquals(13, tongDaySoLe.tongSoLe(arr));
    }

    @Test
    void test_1PhanTuChan(){
        int[] arr = {4};
        assertEquals(0, tongDaySoLe.tongSoLe(arr));
    }

    @Test
    void test_GiaTriBien(){
        assertEquals(Integer.MAX_VALUE, tongDaySoLe.tongSoLe(new int[]{Integer.MAX_VALUE}));
    }
}