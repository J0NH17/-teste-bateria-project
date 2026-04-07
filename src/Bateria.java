 
//TESTAnDO GIT E GIT HUB
public class Bateria {
    
    private int nivel=100;

    
    public int carregar(){
       return nivel =100;
    }
    public int usar(){
        if(nivel<=0 ){
            return nivel=0;
        }
       return nivel -=20;
    }
   
            
    public int status(){
        if(nivel>=0 && nivel <=20){
            System.out.print("Status da bateria: Fraca [| 🔌 ]\n");
            
            return nivel;
      
        }else if(nivel>=21 && nivel <=70){
            System.out.print("Status da bateria: Média [|||  ]\n");
           
            return nivel;
        }else {
            System.out.print("Status da bateria: Alta [|||||]\n");

            return nivel;
        }
    
    } 
    public int getNivel() {
       return nivel;
    }

    public void setNivel(int nivel) {
        if(nivel>=0 && nivel<=100){
        this.nivel = nivel;
        }else{
            System.out.println("Valor inválido :( ");
        }
    }
    
    
    
}

