import org.springframework.core.io.Resource;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import model.Student;
import model.Address;
public class Test {

	public static void main(String[] args) {
		
		Resource r = new ClassPathResource("app.xml");
		
		BeanFactory factory = new XmlBeanFactory(r);
		System.out.println("\n\n");
		
			Student s1 = (Student)factory.getBean("obj");
			System.out.println(s1);

	}

}
