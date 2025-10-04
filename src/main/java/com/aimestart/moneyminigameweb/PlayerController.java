package com.aimestart.moneyminigameweb;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/Money mini game web")
public class PlayerController {
    private Player player;
    private double currentDayGoal;
    private int actionsRemaining;
    private int amount;
    private double randomchance = Math.random();
@GetMapping("/wow")
    public String hello(){
        String sentence = "hello";
        return sentence;
    }

    @PostMapping("/start")
    public String startGame(@RequestParam String username){
        this.player = new Player(username);
        this.currentDayGoal = player.getMoney() + 1000 * player.getDay() * (Math.random() * 3) + 0.5;
        this.actionsRemaining = 3;
        return String.format(
                "Day " + player.getDay() + " started! Goal: " + currentDayGoal + "| Actions left: "
                + actionsRemaining + "| Money: " + player.getMoney()
        );
    }

    @PostMapping("/action")
    public String performAction(@RequestParam int choice, @RequestParam(required = false, defaultValue = "0") int amount) {
        if (player == null) return "Start a game first!";
        if (actionsRemaining <= 0) return "No actions left! Advance to the next day.";

        String result = "";

        switch (choice) {
            case 1:
                actionsRemaining--;
                player.setMoney(player.getMoney() + 500 * player.getDay());
                result = String.format("+$%d! Money: $%d", 500 * player.getDay(), player.getMoney());

                break;
            case 2:
                actionsRemaining--;
                if (Math.random() <= randomchance) {
                    player.setMoney(player.getMoney() * 2);
                    result = String.format("Lucky! Money doubled: $%d", player.getMoney());
                } else {
                    result = String.format("Unlucky! Money remains: $%d", player.getMoney());
                }

                break;
            case 3:
                actionsRemaining--;
                if (amount != 0 && amount > 0 && player.getMoney() >= amount) {
                    player.setBank(player.getBank() + amount);
                    player.setMoney(player.getMoney() - amount);
                    result = String.format("Deposited $%d. Bank: $%d, Money: $%d", amount, player.getBank(), player.getMoney());
                } else {
                    result = "Invalid deposit amount or insufficient funds!";
                }

                break;
            case 4:
                actionsRemaining--;
                if (amount != 0 && amount > 0 && player.getBank() >= amount) {
                    player.setBank(player.getBank() - amount);
                    player.setMoney(player.getMoney() + amount);
                    result = String.format("Withdrew $%d. Bank: $%d, Money: $%d", amount, player.getBank(), player.getMoney());
                } else {
                    result = "Invalid withdrawal amount or insufficient bank funds!";
                }

                break;
        }




        if (actionsRemaining <= 0) {
            actionsRemaining = 0;
            return checkDayResult(result);
        } else {
            return String.format("%s | Actions left: %d", result, actionsRemaining);
        }
    }


    @PostMapping("/next-day")
    public String nextDay() {
        if (player.getMoney() >= currentDayGoal) {
            player.setDay(player.getDay() + 1);
            currentDayGoal += player.getMoney() + 1000 * player.getDay() * (Math.random() * 3) + 0.5;
        actionsRemaining = 3;
        randomchance = Math.random();
            return String.format(
                    "Day " + player.getDay() + " started! Goal: " + currentDayGoal + "| Money: " + player.getMoney()
            );

        } else {
            player.setHighscore(player.getMoney());
            return String.format(
                    "Game Over! Final Score: $%d (Goal was $%.2f)",
                    player.getMoney(), currentDayGoal
            );
        }
    }


    private String checkDayResult(String previousResult) {
        actionsRemaining = 0;
        if (player.getMoney() >= currentDayGoal) {
            return String.format(
                    "%s | Day %d complete! Press next day to continue.",
                    previousResult, player.getDay()
            );
        } else {
            player.setHighscore(player.getMoney());
            actionsRemaining = 0;
            return String.format(
                    "%s | Failed Day %d! Final Score: $%d",
                    previousResult, player.getDay(), player.getMoney()
            );
        }
    }

    @GetMapping("/status")
    public Player getStatus() {
        return player;
    }
    @GetMapping("/game-state")
    public GameState getGameState() {
        return new GameState(player, currentDayGoal, actionsRemaining);
    }


    public static class GameState {
        private Player player;
        private double currentDayGoal;
        private int actionsRemaining;

        public GameState(Player player, double currentDayGoal, int actionsRemaining) {
            this.player = player;
            this.currentDayGoal = currentDayGoal;
            this.actionsRemaining = actionsRemaining;
        }


        public Player getPlayer() { return player; }
        public double getCurrentDayGoal() { return currentDayGoal; }
        public int getActionsRemaining() { return actionsRemaining; }
    }
}

