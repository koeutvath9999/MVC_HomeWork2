package view;

import model.User;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class TableView {
    public static void display(List<User> users){
        Table table = new Table(6, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        String[] columName = {"id","uuid","name","email","password","profile"};
        for (String col : columName) {
            table.addCell(col);
        }

        for (User user : users) {
            table.addCell(String.valueOf(user.getId()));
            table.addCell(user.getUuid());
            table.addCell(user.getName());
            table.addCell(user.getEmail());
            table.addCell(user.getPassword());
            table.addCell(user.getProfile());
        }

        System.out.println(table.render());
    }
}
