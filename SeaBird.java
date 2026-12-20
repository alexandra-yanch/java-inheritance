public class SeaBird extends Animal {

  private String habitat;
  private double maxDiveDepth;
  private double swimSpeed;
  private double wingsSpan;

  public SeaBird(String name, int age, double weight, boolean mammal,
                 String habitat, double maxDiveDepth, double swimSpeed,
                 double wingsSpan) {
    super(name, age, weight, mammal);
    this.habitat = habitat;
    this.maxDiveDepth = maxDiveDepth;
    this.swimSpeed = swimSpeed;
    this.wingsSpan = wingsSpan;
  }

  public void drift() { System.out.println(getName() + " дрейфует на волнах"); }
  public void fly() { System.out.println(getName() + " летает"); }
  public void swim() { System.out.println(getName() + " плавает"); }

  public String getHabitat() { return habitat; }
  public void setHabitat(String habitat) { this.habitat = habitat; }
  public double getMaxDiveDepth() { return maxDiveDepth; }
  public void setMaxDiveDepth(double maxDiveDepth) {
    this.maxDiveDepth = maxDiveDepth;
  }
  public double getSwimSpeed() { return swimSpeed; }
  public void setSwimSpeed(double swimSpeed) { this.swimSpeed = swimSpeed; }
  public double getWingsSpan() { return wingsSpan; }
  public void setWingsSpan(double wingsSpan) { this.wingsSpan = wingsSpan; }
}