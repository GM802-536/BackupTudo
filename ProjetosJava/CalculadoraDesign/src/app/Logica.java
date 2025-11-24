/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import javax.swing.JTextField;

/**
 *
 * @author User
 */
public class Logica {
    private String primeiroNumero="";
    private String segundoNumero="";
    private String operando= "";
    private double resultado = 0;
    private int contNumero = 1;
    private boolean novoCalculo = true;
    private String ultimoBotao = "nenhum";
    boolean divZero = false;

    
    
    
    public void setOperando(String operador){
        operando=operador;
    }
    
    public void setPrimeiroNumero(String clicado){
        primeiroNumero = clicado;
    }
    
    public void setSegundoNumero(String clicado){
        segundoNumero = clicado;
    }

    public String getPrimeiroNumero() {
        return primeiroNumero;
    }

    public String getSegundoNumero() {
        return segundoNumero;
    }

    public void setarOutputTela(int cont, JTextField tela) {
        if(divZero){
            tela.setText("Nao da pra dividir por zero");
            resetar();
            
        }
        else if(cont==1){
            tela.setText(primeiroNumero);
            
        }
        else if(cont==2){
            tela.setText(segundoNumero);
        }
        
    }

    public void calcularResultado() {
        if(primeiroNumero.isEmpty()) primeiroNumero="0";
        if(!segundoNumero.isEmpty() && !primeiroNumero.isEmpty()){
            switch (operando){
                case "+": resultado = Double.parseDouble(primeiroNumero) + Double.parseDouble(segundoNumero);
                          break;
                case "-": resultado = Double.parseDouble(primeiroNumero) - Double.parseDouble(segundoNumero);
                          break;           
                case "*": resultado = Double.parseDouble(primeiroNumero) * Double.parseDouble(segundoNumero);
                          break;
                case "/": if (!segundoNumero.equals("0")) { 
                            resultado = Double.parseDouble(primeiroNumero) / Double.parseDouble(segundoNumero);
                          } 
                          else {
                            divZero = true;
                          }
                          break;
                default : resultado = Double.parseDouble(primeiroNumero);
                          break;
            }
        
        }
        
        if(operando=="/" && segundoNumero.equals("0")) divZero = true;
        if(!divZero)primeiroNumero = (resultado % 1 == 0) ? String.format("%.0f", resultado) : String.valueOf(resultado);    

        segundoNumero = "";
                
    }
    public void resetar(){
        primeiroNumero="";
        segundoNumero="";
        resultado=0; 
        contNumero=1;
        divZero=false;
        novoCalculo = false;
    }
    
    public void botaoNumeros(JTextField tela, String numero){
        if(novoCalculo==true){
            setPrimeiroNumero("");
            contNumero=1;
            novoCalculo = false;
        }
        if (contNumero == 1){   
            primeiroNumero += numero;
            
               
        }
        else if(contNumero == 2){
            segundoNumero += numero;
        }
        ultimoBotao = "numero";
        setarOutputTela(contNumero, tela);
    }
    
    public void botaoOperadores(JTextField tela, String operador){    
        novoCalculo = false;
        if(contNumero == 1){
            setOperando(operador);
            tela.setText(operador);
            contNumero=2;
        }
        else if(contNumero == 2){
            if(primeiroNumero.isEmpty()) setPrimeiroNumero("0");
            calcularResultado();
            setarOutputTela(1, tela);   
            setOperando(operador);            
        }
        ultimoBotao = "operador";
    }    
    
    
    public void botaoIgual(JTextField tela){
        calcularResultado();
        novoCalculo = true;
        contNumero=1;
        setarOutputTela(1, tela);
        ultimoBotao = "igual";
        
    }
    
    public void botaoClear(JTextField tela){
        resetar();
        tela.setText("");
        ultimoBotao = "clear";
    }
    
    public void botaoDecimal(JTextField tela){
        if(novoCalculo==true){
            setPrimeiroNumero("0.");
            contNumero=1;
            novoCalculo = false;
        }
        if(contNumero == 1){
            if (primeiroNumero.isEmpty()){
                primeiroNumero="0.";
            }
            else if(!primeiroNumero.contains(".")){
                primeiroNumero += ".";
            }
                
        }
        else if(contNumero == 2){
            if (segundoNumero.isEmpty()){
                segundoNumero="0.";
            }
            else if(!segundoNumero.contains(".")){
                segundoNumero += ".";
            }          
        }
        ultimoBotao = "decimal";
        setarOutputTela(contNumero, tela);
    }
    
    public void botaoApagar(JTextField tela){     
        if(ultimoBotao.equals("operador") || ultimoBotao.equals("igual"));
        else{
            if(contNumero == 1){
                if (!primeiroNumero.isEmpty())
                    primeiroNumero = primeiroNumero.substring(0, primeiroNumero.length() - 1);  
            }
            else if(contNumero == 2){
                if (!segundoNumero.isEmpty())
                    segundoNumero = segundoNumero.substring(0, segundoNumero.length() - 1);       
            }

            setarOutputTela(contNumero, tela);
        }
    }
}
