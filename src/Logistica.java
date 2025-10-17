import java.util.*;

    public class Logistica {
        private List<Envio> envios = new ArrayList<>();

        public void agregarEnvio(Envio e) {
            // podríamos validar unicidad de código primero
            envios.add(e);
        }

        public boolean retirarEnvio(String codigo) {
            return envios.removeIf(e -> e.getCodigo().equals(codigo));
        }

        public List<Envio> listarEnvios() {
            return Collections.unmodifiableList(envios);
        }
    }

