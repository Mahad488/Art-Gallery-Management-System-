import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

//                         INTERFACE
interface Manageable {
    void add();
    void view();
    void update();
    void delete();
}

// ------------------ ABSTRACT CLASS ---------------
abstract class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract String display();
}

// --------------------- ARTIST --------------
class Artist extends Person {
    public Artist(int id, String name) {
        super(id, name);
    }

    public String display() {
        return "Artist ID : " + id + "\nName : " + name + "\n--------------------\n";
    }

    public String toFile() {
        return "ID : " + id + "\nName : " + name + "\n----";
    }
}

// -------------------- ARTWORK ---------------
class Artwork {
    int id;
    String title;
    int artistId;
    double price;

    public Artwork(int id, String title, int artistId, double price) {
        this.id = id;
        this.title = title;
        this.artistId = artistId;
        this.price = price;
    }

    public String display() {
        return "Artwork ID : " + id + "\nTitle : " + title + "\nArtist ID : " + artistId + "\nPrice : " + price + "\n--------------------\n";
    }

    public String toFile() {
        return "ID : " + id + "\nTitle : " + title + "\nArtistID : " + artistId + "\nPrice : " + price + "\n----";
    }
}

// ------------------ EXHIBITION ----------------
class Exhibition {
    int id;
    String name;
    String status;

    public Exhibition(int id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public String display() {
        return "Exhibition ID : " + id + "\nName : " + name + "\nStatus : " + status + "\n--------------------\n";
    }

    public String toFile() {
        return "ID : " + id + "\nName : " + name + "\nStatus : " + status + "\n----";
    }
}

// --------------------- ARTIST MANAGER -----------------
class ArtistManager implements Manageable {
    ArrayList<Artist> list = new ArrayList<>();
    File file = new File("artists.txt");

    ArtistManager() { load(); }

    void load() {
        try {
            file.createNewFile();
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                if (d.length == 2)
                    list.add(new Artist(Integer.parseInt(d[0]), d[1]));
            }
        } catch (Exception e) {}
    }

    void save() {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (Artist a : list) pw.println(a.toFile());
        } catch (Exception e) {}
    }

    public void add() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artist ID"));
            String name = JOptionPane.showInputDialog("Enter Name");
            list.add(new Artist(id, name));
            save();
        } catch (Exception e) {}
    }

    public void view() {
        StringBuilder sb = new StringBuilder();
        for (Artist a : list) sb.append(a.display());
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No Records" : sb);
    }

    public void update() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artist ID"));
        boolean found = false;
        for (Artist a : list) {
            if (a.id == id) {
                a.name = JOptionPane.showInputDialog("Enter New Name");
                found = true;
                save();
                break;
            }
        }
        if (!found)
            JOptionPane.showMessageDialog(null, "Invalid ID – No record found");
    }

    public void delete() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artist ID"));
        Iterator<Artist> it = list.iterator();
        boolean found = false;
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove(); found = true; save(); break;
            }
        }
        JOptionPane.showMessageDialog(null, found ? "ID deleted successfully" : "Invalid ID – No record found");
    }
}

// ------------------------ ARTWORK MANAGER ------------------
class ArtworkManager implements Manageable {
    ArrayList<Artwork> list = new ArrayList<>();
    File file = new File("artworks.txt");

    ArtworkManager() { load(); }

    void load() {
        try {
            file.createNewFile();
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                if (d.length == 4)
                    list.add(new Artwork(Integer.parseInt(d[0]), d[1], Integer.parseInt(d[2]), Double.parseDouble(d[3])));
            }
        } catch (Exception e) {}
    }

    void save() {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (Artwork a : list) pw.println(a.toFile());
        } catch (Exception e) {}
    }

    public void add() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artwork ID"));
            String title = JOptionPane.showInputDialog("Enter Title");
            int aid = Integer.parseInt(JOptionPane.showInputDialog("Enter Artist ID"));
            double price = Double.parseDouble(JOptionPane.showInputDialog("Enter Price"));
            list.add(new Artwork(id, title, aid, price));
            save();
        } catch (Exception e) {}
    }

    public void view() {
        StringBuilder sb = new StringBuilder();
        for (Artwork a : list) sb.append(a.display());
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No Records" : sb);
    }

    public void update() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artwork ID"));
        boolean found = false;
        for (Artwork a : list) {
            if (a.id == id) {
                a.title = JOptionPane.showInputDialog("Enter New Title");
                found = true; save(); break;
            }
        }
        if (!found)
            JOptionPane.showMessageDialog(null, "Invalid ID – No record found");
    }

    public void delete() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Artwork ID"));
        Iterator<Artwork> it = list.iterator();
        boolean found = false;
        while (it.hasNext()) {
            if (it.next().id == id) { it.remove(); found = true; save(); break; }
        }
        JOptionPane.showMessageDialog(null, found ? "ID deleted successfully" : "Invalid ID – No record found");
    }
}

// --------------------- EXHIBITION MANAGER ----------------
class ExhibitionManager implements Manageable {
    ArrayList<Exhibition> list = new ArrayList<>();
    File file = new File("exhibitions.txt");

    ExhibitionManager() { load(); }

    void load() {
        try {
            file.createNewFile();
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                if (d.length == 3)
                    list.add(new Exhibition(Integer.parseInt(d[0]), d[1], d[2]));
            }
        } catch (Exception e) {}
    }

    void save() {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (Exhibition e : list) pw.println(e.toFile());
        } catch (Exception e) {}
    }

    public void add() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Exhibition ID"));
            String name = JOptionPane.showInputDialog("Enter Name");
            String status = JOptionPane.showInputDialog("Enter Status");
            list.add(new Exhibition(id, name, status)); save();
        } catch (Exception e) {}
    }

    public void view() {
        StringBuilder sb = new StringBuilder();
        for (Exhibition e : list) sb.append(e.display());
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No Records" : sb);
    }

    public void update() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Exhibition ID"));
        boolean found = false;
        for (Exhibition e : list) {
            if (e.id == id) {
                e.status = JOptionPane.showInputDialog("Enter New Status");
                found = true; save(); break;
            }
        }
        if (!found)
            JOptionPane.showMessageDialog(null, "Invalid ID – No record found");
    }

    public void delete() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Exhibition ID"));
        Iterator<Exhibition> it = list.iterator();
        boolean found = false;
        while (it.hasNext()) {
            if (it.next().id == id) { it.remove(); found = true; save(); break; }
        }
        JOptionPane.showMessageDialog(null, found ? "ID deleted successfully" : "Invalid ID – No record found");
    }
}

// ------------------------- MAIN -------------------
public class ArtGalleryApp extends JFrame implements ActionListener {

    ArtistManager am = new ArtistManager();
    ArtworkManager awm = new ArtworkManager();
    ExhibitionManager em = new ExhibitionManager();

    JButton artist = new JButton("Artist Management");
    JButton artwork = new JButton("Artwork Management");
    JButton exhibition = new JButton("Exhibition Management");

    public ArtGalleryApp() {
        setTitle("Online Art Gallery System");
        setSize(400, 250);
        setLayout(new GridLayout(3, 1, 10, 10));

        add(artist); add(artwork); add(exhibition);
        artist.addActionListener(this);
        artwork.addActionListener(this);
        exhibition.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Manageable m = null;
        if (e.getSource() == artist) m = am;
        if (e.getSource() == artwork) m = awm;
        if (e.getSource() == exhibition) m = em;

        String[] options = {"Add", "View", "Update", "Delete"};
        int ch = JOptionPane.showOptionDialog(null, "Choose Option", "Menu",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        if (ch == 0) m.add();
        else if (ch == 1) m.view();
        else if (ch == 2) m.update();
        else if (ch == 3) m.delete();
    }

    public static void main(String[] args) {
        new ArtGalleryApp();
    }
}
