import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutionException;

public class Clinica {
        private PriorityQueue<Paciente> colaPaciente;


        public Clinica(){
            colaPaciente = new PriorityQueue<>();
    }

    public void acolar(Paciente p){
            colaPaciente.add(p);
    }

    public Paciente desencolar() throws Exception {
            if (colaPaciente.isEmpty())
                throw new Exception("No hay elementos");
            return colaPaciente.poll();
    }

    public ArrayList<Paciente> listarPacientes(){
            return new ArrayList<>(colaPaciente);
    }





}
