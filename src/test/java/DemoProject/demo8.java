package DemoProject;

public class demo8 {

   
    static class Animal {
        
        public void makeSound() {
            System.out.println("The animal makes a sound.");
        }
    }

    
    static class Dog extends Animal {
        
        @Override
        public void makeSound() {
            System.out.println("The dog barks.");
        }
    }

    
    static class Cat extends Animal {
        
        @Override
        public void makeSound() {
            System.out.println("The cat meows.");
        }
    }

    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        Animal myDog = new Dog(); // Correctly instantiate top-level classes
        Animal myCat = new Cat(); // Correctly instantiate top-level classes

        myAnimal.makeSound(); // Output: "The animal makes a sound."
        myDog.makeSound();    // Output: "The dog barks."
        myCat.makeSound();    // Output: "The cat meows."
    }
}
