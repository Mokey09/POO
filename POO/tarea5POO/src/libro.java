public class libro {
    private String titulo;
    private String autor;
    private String isbn;


    public libro(String isbn, String autor, String titulo) {
        setIsbn(isbn);
        this.autor = autor;
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn.length() == 10 && compruebaIsbn10(isbn)) {
            this.isbn = isbn;
        } else if ((isbn.length() == 13) && compruebaIsbn13(isbn)){
            this.isbn = isbn;
        }else{
            this.isbn = " ";
        }


    }

    private boolean compruebaIsbn10(String isbn) {
        int sumaTotal = 0;
        if (isbn.length() == 10) {
            for (int i = 0; i < isbn.length(); i++) {
                sumaTotal += Character.getNumericValue(isbn.charAt(i) ) * (i + 1);
            }
            if (sumaTotal % 11 == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean compruebaIsbn13(String isbn) {
        int numeroFinal=0;
        int sumaTotal = 0;
        boolean check=false;
        if (isbn.length() == 13) {
            for (int i = 0; i < isbn.length(); i++) {
                // Si es par
                if ((i+ 1) % 2 == 0) {
                    sumaTotal += Character.getNumericValue(isbn.charAt(i) ) * 3;
                //Si es impar
                } else if ((i+1) == isbn.length()){
                   numeroFinal = Character.getNumericValue(isbn.charAt(i));
                   i++;
                }
                if ((i+ 1) % 2 != 0){
                    sumaTotal += Character.getNumericValue(isbn.charAt(i) );
                }
            }
        }
        if ((10-(sumaTotal % 10))  == numeroFinal) {
            check=true;
            sumaTotal+=numeroFinal;
        }
        if(sumaTotal%10==0 && check){
            this.isbn= isbn;
            return true;
        }

        return false;
    }
    public void VerInfoLibro(){
        System.out.println("ISBN: " + getIsbn() + " Titulo: " + getTitulo() + " Autor: " + getAutor() );
    }
    public void ModificarTitulo(String titulo){
        this.titulo = titulo;
    }
    public void ModificarISBN(String ISBN){
        this.isbn = ISBN;
    }
    public void ModificarAutor(String Autor){
        this.autor = Autor;
    }
}

