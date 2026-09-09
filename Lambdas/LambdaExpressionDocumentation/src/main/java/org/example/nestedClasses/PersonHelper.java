package org.example.nestedClasses;
import org.example.Predicate;

import java.util.List;

/**
 * Questions which come to mind -:
 *
 * What is an abstract method, What is an abstract class
 * What is an interface method, What is an interface class
 * What does the static keyword do
 */

public class PersonHelper {

    //Approach 6
    public static void predicatePersonLambda(List<Person> personList){
        printPersonPredicate(personList,
                p -> p.gender == Person.Sex.MALE && p.getAge() >= 18 && p.getAge() <= 25);
    }

    public static void printPersonPredicate(List<Person> personList, Predicate<Person> tester){
        for (Person person: personList){
            if(tester.test(person)){
                person.printPerson();
            }
        }
    }

    //Approach 5
    public static void lambdaAnnonymous(List<Person> personList){
        printPersonsInterface(personList, (Person p) ->
             p.gender == Person.Sex.MALE && p.getAge() >= 18 && p.getAge() <= 25
        );
    }

    //Approach 4
    public static void annonymousClass(List<Person> personList){
        printPersonsInterface(personList, new CheckPerson() {
            @Override
            public boolean test(Person person) {
                return person.gender == Person.Sex.MALE && person.getAge() >= 18 && person.getAge() <= 25;
            }
        });
    }

    //Approach 3
    public static void printPersonsInterface(List<Person> personList, CheckPerson tester){
        for (Person person: personList){
            if(tester.test(person)){
                person.printPerson();
            }
        }
    }


    //Approach 2
    public static void printPersonsOlderThanSpecifiedAge(List<Person> personList, int low, int high){
        //what happens if person datatype needs to be change or extended
        for(Person person: personList){
            //code is now to specific, what if we want to print a different range
            //what if the datatype of age changes
            if(person.getAge() <= low && person.getAge() < high){
                person.printPerson();
            }
        }
    }



    //Approach 1
    //why is this static?
    public static void printPersonsOlderThan(List<Person> roster, int age){
        //what happens if we are changing the datatype of person
        for(Person person: roster){
            //what happens when we want to print multiple ages
            //what happens if we change the age datatype
            if(person.getAge() >= age){
                person.printPerson();
            }
        }
    }

    //Approach 3 continued
//    @Override
//    public boolean test(Person person) {
////        if(person.gender == Person.Sex.MALE && person.getAge() >= 18 && person.getAge() <= 25){
////            return true;
////        }
//        //The return is basically the equation inside the if-statement
//        return person.gender == Person.Sex.MALE && person.getAge() >= 18 && person.getAge() <= 25;
//    }
}
