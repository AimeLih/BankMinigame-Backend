package com.aimestart.moneyminigameweb;

import java.util.Scanner;


public class Player {
    String username;
    int Highscore;
    int money;
    int day;
    int bank;
    Scanner scan = new Scanner(System.in);

    public Player(String username) {
        this.username = username;
        this.Highscore = 0;
        this.money = 1000;
        this.day = 1;
        this.bank = 0;

    }

    public int getBank() {
        return bank;
    }

    public void setBank(int bank) {
        this.bank = bank;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getHighscore() {
        return Highscore;
    }

    public void setHighscore(int highscore) {
        Highscore = highscore;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void RandomMoney() {
        this.money = (int) (Math.random() * 10000);
    }

    public void newDay() {
        boolean active = true;
        while (active) {
            this.day++;
            System.out.println("Welcome to day " + this.getDay());

            int z = 0;
            double goal = 1000 * this.day * (int) (Math.random() * 3) + 0.5;
            while (z < 3) {
                int randommoney = (int) (Math.random() * 100) + 1;
                System.out.println("You have 3 tries to get above " + goal);
                System.out.println("1. Collect " + 500 * this.day + " money \n" +
                        "2." + randommoney + "% chance to double current money \n" +
                        "3. Deposit a sum into your bank \n" +
                        "4. Retrieve money from your bank  ");
                int s1 = scan.nextInt();

                switch (s1) {
                    case 1:
                        this.setMoney(this.getMoney() + 500 * this.day);
                        z++;
                        System.out.println("Current money is now " + this.getMoney());
                        break;
                    case 2:
                        int chance = (int) (Math.random() * 100) + 1;


                        if (chance <= randommoney) {
                            this.setMoney(this.getMoney() * 2);
                            System.out.println("You got lucky! ");
                            System.out.println("Money is now " + this.getMoney());
                        } else {
                            System.out.println("Unlucky! You didn't double your money.");
                        }
                        z++;
                        break;
                    case 3:

                        System.out.println("How much would you like to deposit?");
                        int amount = scan.nextInt();
                        this.bank = amount;
                        this.money -= amount;
                        z++;
                        break;
                    case 4:
                        System.out.println("How much would you like to withdraw?");

                        System.out.println("You have " + this.bank + " in your bank.");
                        int amount2 = scan.nextInt();
                        if (this.bank >= amount2) {
                            this.bank = this.bank - amount2;
                            this.setMoney(this.getMoney() + amount2);
                        } else {
                            System.out.println("You don't have enough money in your bank!");
                        }
                        z++;
                        break;
                }
            }
            if (this.money < goal) {
                System.out.println("You've failed. Game over :(");
                this.setHighscore(this.getMoney());
                break;
            } else {
                System.out.println("Awesome you've gotten through another day");
            }
        }
    }

}

