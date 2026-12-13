package com.example.exceptions;

public class UserValidator {
        public static int test = 10;
       public void checkAge(int age){
            if (age < 0) {
                throw  new InvalidAgeException("Возраст не может быть отрицательным");
            } else if(age < 18) {
                throw  new InvalidAgeException("Возраст должен быть 18+");
            } else {
                System.out.println("Доступ разрешён!");
            }
       }
       public static void setTest(int a){
           test = a;
       }
}
