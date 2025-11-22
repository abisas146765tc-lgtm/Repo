public class Cat extends Animal {
    String color;
    public Cat(String name,int age,String color) {
    super(name,age);
    this.color = color;
    }
    @Override
    public void makeSound(){
        System.out.println(name+" is Meowing");
    }
    public void scratch(){
        System.out.println(name+" is scratching the furniture");
    }
}
