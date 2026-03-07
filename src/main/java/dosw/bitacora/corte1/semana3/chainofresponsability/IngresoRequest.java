package dosw.bitacora.corte1.semana3.chainofresponsability;

public class IngresoRequest {
    private boolean pasaporteValido;
    private boolean antecedentesLimpios;
    private boolean motivoValido;
    private boolean aprobado;

    public IngresoRequest(boolean pasaporteValido, boolean antecedentesLimpios, boolean motivoValido) {
        this.pasaporteValido = pasaporteValido;
        this.antecedentesLimpios = antecedentesLimpios;
        this.motivoValido = motivoValido;
    }

    public boolean getPasaporteValido() {
        return pasaporteValido;
    }

    public boolean getAntecedentesLimpios() {
        return antecedentesLimpios;
    }

    public boolean getMotivoValido() {
        return motivoValido;
    }

    public void setPasaporteValido(boolean pasaporteValido) {
        this.pasaporteValido = pasaporteValido;
    }

    public void setAntecedentesLimpios(boolean antecedentesLimpios) {
        this.antecedentesLimpios = antecedentesLimpios;
    }

    public void setMotivoValido(boolean motivoValido) {
        this.motivoValido = motivoValido;
    }

    public void setAprobado(boolean aprobado) {
        this.aprobado = aprobado;
    }


}

