public class Penguin extends SeaBird {

  private String species;
  private double height;
  private String plumageColor;

  public Penguin(String name, int age, double weight, boolean mammal,
                 String habitat, double maxDiveDepth, double swimSpeed,
                 double wingsSpan, String species, double height,
                 String plumageColor) {
    super(name, age, weight, mammal, habitat, maxDiveDepth, swimSpeed,
          wingsSpan);
    this.species = species;
    this.height = height;
    this.plumageColor = plumageColor;
  }

  public void slideOnBelly() {
    System.out.println(getName() + " скользит на брюхе");
  }

  public void incubateEgg() {
    System.out.println(getName() + " высиживает яйцо");
  }

  public void climbOnIce() {
    System.out.println(getName() + " забирается на льдину");
  }

  @Override
  public void fly() {
    System.out.println(getName() + " не умеет летать, но машет крыльями");
  }

  public String getSpecies() { return species; }
  public void setSpecies(String species) { this.species = species; }
  public double getHeight() { return height; }
  public void setHeight(double height) { this.height = height; }
  public String getPlumageColor() { return plumageColor; }
  public void setPlumageColor(String plumageColor) {
    this.plumageColor = plumageColor;
  }
}