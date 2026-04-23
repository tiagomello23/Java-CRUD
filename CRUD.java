import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class CRUD {
    private String fileName;

    public CRUD(String fileName) {
        this.fileName = fileName;
    }

    public void create(ArrayList<String> terms) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String linha = br.readLine();
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            while (linha != null) {
                String palavras[] = linha.split(",");

                for (int i = 0; i < palavras.length; i++) {
                    bw.write(palavras[i]);
                    if (i + 1 < terms.size())
                        bw.write(',');
                }

                linha = br.readLine();
                bw.write('\n');
            }

            for (int j = 0; j < terms.size(); j++) {
                bw.write(terms.get(j));
                if (j + 1 < terms.size()) {
                    bw.write(',');
                }
            }

            br.close();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String[] read(String nome) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String linha = br.readLine();
            while (linha != null) {
                String palavras[] = linha.split(",");

                for (int i = 0; i < palavras.length; i++) {
                    if (nome.compareTo(palavras[i]) == 0) {
                        br.close();
                        return palavras;
                    }
                }

                linha = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(ArrayList<String> terms) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String linha = br.readLine();
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            while (linha != null) {
                String palavras[] = linha.split(",");

                for (int i = 0; i < palavras.length; i++) {
                    int j;

                    for (j = 0; j < (terms.size() / 2) + 1; j++) {
                        if (terms.get(j).compareTo(palavras[i]) == 0) {
                            bw.write(terms.get(j + terms.size() / 2));
                            j = terms.size() - 1;
                        }
                    }

                    if (j != terms.size())
                        bw.write(palavras[i]);

                    if (i + 1 < terms.size())
                        bw.write(',');
                }

                linha = br.readLine();
                bw.write('\n');
            }
            br.close();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void delete(ArrayList<String> terms) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String linha = br.readLine();
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            while (linha != null) {
                String palavras[] = linha.split(",");
                boolean del = false;

                for (int i = 0; i < palavras.length; i++) {
                    del = false;
                    for (int j = 0; j < terms.size(); j++) {
                        if (terms.get(j).compareTo(palavras[i]) == 0) {
                            del = true;
                        }
                    }
                    if (!del) {
                        bw.write(palavras[i]);
                        if (i + 1 < terms.size())
                            bw.write(',');
                    }
                }

                linha = br.readLine();
                if (!del)
                    bw.write('\n');
            }
            br.close();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
