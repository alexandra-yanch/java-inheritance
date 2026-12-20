public class Animal {

  private String name;
  private int age;
  private double weight;
  private boolean mammal;

  public Animal(String name, int age, double weight, boolean mammal) {
    this.name = name;
    this.age = age;
    this.weight = weight;
    this.mammal = mammal;
  }

  public void move() { System.out.println(name + " двигается"); }
  public void eat() { System.out.println(name + " ест"); }
  public void sleep() { System.out.println(name + " спит"); }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public int getAge() { return age; }
  public void setAge(int age) { this.age = age; }
  public double getWeight() { return weight; }
  public void setWeight(double weight) { this.weight = weight; }
  public boolean isMammal() { return mammal; }
  public void setMammal(boolean mammal) { this.mammal = mammal; }
}