public class Dog extends Animal{
    String breed;
    public Dog(String name,int age, String breed){
        super(name,age);
        this.breed = breed;
    }
    @Override
    public void makeSound(){
        System.out.println(name+" is barking");
    }

    public void fetch(){
        System.out.println(name+" is fetching a ball");
    }


    }

