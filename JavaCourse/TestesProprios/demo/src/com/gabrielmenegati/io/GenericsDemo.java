package com.gabrielmenegati.io;

import java.util.List;

public class GenericsDemo {
    public void set(T value){
        this.value = value;
    }
      public <T> T get(){
        return value;
    }

    public static void main(String[] args) {
        GenericsDemo<Object> gd = new GenericsDemo<>();
        gd.set("yo");
        System.out.println(gd.get());
    }
}
