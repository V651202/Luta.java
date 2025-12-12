package org.example.UFC;

public class fighter {

    private String name;
    private String nationality;
    private int age;
    private float weight;
    private float height;
    private int victories;
    private int losses;
    private int draws;
    private String category;

    public fighter(String name, String nationality, int age, float weight, float height, int victories, int losses, int draws) {
        this.name = name;
        this.nationality = nationality;
        this.age = age;
        this.height = height;
        this.victories = victories;
        this.losses = losses;
        this.draws = draws;
        this.setWeight(weight);
    }

    public String getName() { return name; }
    private void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    private void setAge(int age) { this.age = age; }

    public String getCategory() { return category; }

    private void updateCategory() {
        if (this.weight < 52.2f) {
            this.category = "Invalid";
        } else if (this.weight <= 70.3f) {
            this.category = "Light";
        } else if (this.weight <= 83.9f) {
            this.category = "Medium";
        } else if (this.weight <= 120.2f) {
            this.category = "Heavy";
        } else {
            this.category = "Invalid";
        }
    }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public float getWeight() { return weight; }
    public void setWeight(float weight) {
        this.weight = weight;
        updateCategory();
    }

    public float getHeight() { return height; }
    public void setHeight(float height) { this.height = height; }

    public int getVictories() { return victories; }
    public void setVictories(int victories) { this.victories = victories; }

    public int getLosses() { return losses; }
    public void setLosses(int losses) { this.losses = losses; }

    public int getDraws() { return draws; }
    public void setDraws(int draws) { this.draws = draws; }

    public void presentation() {
        System.out.println("===========================");
        System.out.println("THE TIME HAS COME!");
        System.out.println("THE NAME OF THE DEMON IN FRONT OF YOU: " + this.getName());
        System.out.println("COMING DIRECT FROM " + this.getNationality() + " AND FROM THE " + this.getCategory() + " CATEGORY!");
        System.out.println("WITH " + this.getAge() + " YEARS AND " + this.getHeight() + " METERS!");
        System.out.println("WEIGHING " + this.getWeight() + " KGS!");
    }

    public void status() {
        System.out.println("THE GIANT MONSTER WHO HAS " +
                this.getVictories() + " VICTORIES, " +
                this.getLosses() + " LOSSES, " +
                this.getDraws() + " DRAWS!");
    }

    public void win() { this.victories++; }
    public void lose() { this.losses++; }
    public void draw() { this.draws++; }
}
