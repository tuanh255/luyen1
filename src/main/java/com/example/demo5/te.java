package com.example.demo5;

public class te {
    public int tongSoLe(int[] arr){
        if(arr==null||arr.length==0){
            throw new IllegalArgumentException("Mảng không được rỗng hoặc null");
        }
        int tongSoLe =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] % 2 != 0){
                tongSoLe += arr[i];
            }
        }
        return tongSoLe;
    }
}
