package th.ac.ku.eng.kps.cpe.lab1.model;

import java.io.FileOutputStream;

import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

public class TestBookStore {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		Document doc = DocumentFactory.getInstance().createDocument();

		Element root = doc.addElement("bookstore");

		// Book 1
		Element book1 = root.addElement("book");
		book1.addAttribute("ISBN", "0123456001");
		book1.addElement("title").addText("Java For Dummies");
		book1.addElement("author").addText("Tan Ah Teck");
		book1.addElement("category").addText("Programming");
		book1.addElement("year").addText("2009");
		book1.addElement("edition").addText("7");
		book1.addElement("price").addText("19.99");

		// Book 2
		Element book2 = root.addElement("book");
		book2.addAttribute("ISBN", "0123456002");
		book2.addElement("title").addText("More Java For Dummies");
		book2.addElement("author").addText("Tan Ah Teck");
		book2.addElement("category").addText("Programming");
		book2.addElement("year").addText("2008");
		book2.addElement("price").addText("25.99");

		// Book 3
		Element book3 = root.addElement("book");
		book3.addAttribute("ISBN", "0123456010");
		book3.addElement("title").addText("The Complete Guide to Fishing");
		book3.addElement("author").addText("Bill Jones");
		book3.addElement("author").addText("James Cook");
		book3.addElement("author").addText("Mary Turing");
		book3.addElement("category").addText("Fishing");
		book3.addElement("category").addText("Leisure");
		book3.addElement("language").addText("French");
		book3.addElement("year").addText("2000");
		book3.addElement("edition").addText("2");
		book3.addElement("price").addText("49.99");

		FileOutputStream fos = new FileOutputStream("bookstore.xml");

		OutputFormat format = OutputFormat.createPrettyPrint();

		XMLWriter writer = new XMLWriter(fos, format);

		writer.write(doc);
		writer.flush();
		writer.close();

		fos.close();
	}
}