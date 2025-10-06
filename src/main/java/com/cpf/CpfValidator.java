package com.cpf;

public class CpfValidator {
    
    public boolean isValid(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            return false;
        }
        
        cpf = cpf.replaceAll("[^0-9]", "");
        
        if (cpf.length() != 11) {
            return false;
        }
        
        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }
        
        return validaDigitosVerificadores(cpf);
    }
    
    private boolean validaDigitosVerificadores(String cpf) {
        int primeiroDigito = calculaDigitoVerificador(cpf, 10);
        
        if (primeiroDigito != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }
        
        int segundoDigito = calculaDigitoVerificador(cpf, 11);
        
        return segundoDigito == Character.getNumericValue(cpf.charAt(10));
    }
    
    private int calculaDigitoVerificador(String cpf, int peso) {
        int soma = 0;
        int posicao = peso - 1;
        
        for (int i = 0; i < posicao; i++) {
            int digito = Character.getNumericValue(cpf.charAt(i));
            soma += digito * peso;
            peso--;
        }
        
        int resto = soma % 11;
        
        return (resto < 2) ? 0 : (11 - resto);
    }
    
    public String removeFormatacao(String cpf) {
        if (cpf == null) {
            return null;
        }
        return cpf.replaceAll("[^0-9]", "");
    }
    
    public String formata(String cpf) {
        if (cpf == null) {
            return null;
        }
        
        cpf = removeFormatacao(cpf);
        
        if (cpf.length() != 11) {
            return null;
        }
        
        return String.format("%s.%s.%s-%s", 
            cpf.substring(0, 3),
            cpf.substring(3, 6),
            cpf.substring(6, 9),
            cpf.substring(9, 11)
        );
    }
}