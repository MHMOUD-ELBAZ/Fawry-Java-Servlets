package servlets;

import entities.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repositories.ProductRepository;
import utils.ServletUtils;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;

@WebServlet("/products/*")
public class ProductServlet extends HttpServlet {
    private ProductRepository repository;

    @Override
    public void init() throws ServletException {
        repository = new ProductRepository();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        req.setCharacterEncoding("UTF-8");

        String name = ServletUtils.getParameter(req,"name", null);
        float price = Float.parseFloat(ServletUtils.getParameter(req,"price", "0"));
        int quantity = Integer.parseInt(ServletUtils.getParameter(req, "quantity", "0"));

        if(name != null) out.println(repository.create(name, price, quantity));
        else resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "product name is required");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        repository.getProducts().forEach(out::println);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String[] pathData = (req.getPathInfo() == null ? "" : req.getPathInfo()).split("/");

        UUID id = UUID.fromString(pathData[1]);
        boolean deleted = repository.delete(id);

        if(!deleted)
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No product with id = " + id);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        req.setCharacterEncoding("UTF-8");

        UUID id = UUID.fromString(ServletUtils.getParameter(req, "id", ""));
        String name = ServletUtils.getParameter(req,"name", null);
        float price = Float.parseFloat(ServletUtils.getParameter(req,"price", "0"));
        int quantity = Integer.parseInt(ServletUtils.getParameter(req, "quantity", "0"));

        if(name == null || name.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "name can't be null or empty");
            return;
        }

        Product updated = repository.update(id, name, price, quantity);

        if(updated == null)
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No product with id = " + id);
        else out.println(updated);
    }
}
