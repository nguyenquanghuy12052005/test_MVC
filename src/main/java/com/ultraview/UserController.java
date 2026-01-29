package com.ultraview;

import com.ultraview.Model;
import com.ultraview.UserView;

import java.util.Scanner;

public class UserController {
    private Model model;
    private UserView view;

    public UserController(Model model, UserView view) {
        this.model = model;
        this.view = view;
    }

    public void setUserName(String name) {
        model.setName(name);
    }

    public void setUserAge(int age) {
        model.setAge(age);
    }

    public void updateView() {
        view.displayUser(model.getName(), model.getAge());
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int stop = 1;
        int i = 0;
        while (stop == 1) {
            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập tuổi: ");
            int age = sc.nextInt();
            sc.nextLine();


            Model model = new Model(name, age);
            UserView view = new UserView();
            UserController controller = new UserController(model, view);

            controller.updateView();

            System.out.print("Tiếp tục? (1: có, 0: không): ");
            i = sc.nextInt();
            sc.nextLine();
        }

        sc.close();
    }

}
