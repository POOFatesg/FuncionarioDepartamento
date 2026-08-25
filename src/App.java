public class App {
    public static void main(String[] args) {
        Departamento ti = new Departamento("Tecnologia da Informação", "Andar 5");
        Departamento rh = new Departamento("Recursos Humanos", "Andar 2");

        Funcionario func = new Funcionario("João Silva", "Desenvolvedor", ti);

        System.out.println(func);
        System.out.println("Detalhes do Depto: " + func.getDepartamento());

        System.out.println("\nTransferindo funcionário...");
        func.setDepartamento(rh);
        System.out.println(func);
        System.out.println("Detalhes do Novo Depto: " + func.getDepartamento());
    }
}
