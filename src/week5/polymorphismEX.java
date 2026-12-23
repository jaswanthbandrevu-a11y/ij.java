
package week5;

class mat {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class polymorphismEx {

    public static void main(String[] args) {

        mat obj = new mat();

        int res1 = obj.add(10, 20);
        int res2 = obj.add(10, 20, 30);

        System.out.println("Addition of two numbers: " + res1);
        System.out.println("Addition of three numbers: " + res2);
    }
}

/*
polymorphism - 2types

compiletime polymorphism (method overloading)
runtime polymorphism (method overiding)

compileTime polymorphism (method overloading)
---------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
--------------------------------------
runtime polymorphism (method overriding)
----------------------------------------
multiple classes
method name should be same
return type should be same
np of parameters should be same

 */