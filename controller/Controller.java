package controller;

public class Controller{
    public Controller(){
        super();
    }

    /*
    2. Criar uma função recursiva que receba o dividendo e o divisor de uma operação de divisão e, por
    subtrações, exiba o resto da divisão. Os números de entrada devem ser números inteiros.
    */
    
    public int divisaoRecursiva(int dividendo, int divisor){
        if(dividendo == 0 || dividendo < divisor){
            return dividendo;
        }else{
            return divisaoRecursiva(dividendo - divisor, divisor);
        }
    }

    // Ex: 6 / 2
    // rec(2, 6 - 2)
    // rec(2, 4 - 2)
    // rec(2, 2 - 2)
    // rec(2,0) retorna 0
}