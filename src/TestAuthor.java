public class TestAuthor {
    public static void main(String[] args) {
        // Testar construtor
        Author author1 = new Author("Wellington Tuler", "tulermoraes@yahoo.com", 'm');
        System.out.println("Testando construtor: " + author1);

        // Verificar o método toString()
        System.out.println("Verificando toString(): " + author1.toString());

        // Testar o Setter
        author1.setEmail("novo.email@example.com");
        System.out.println("Testando setEmail(): " + author1.getEmail());

        // Testar os Getters
        System.out.println("Testando getName(): " + author1.getName());
        System.out.println("Testando getGender(): " + author1.getGender());
    }
}

