public class GestionPedidos {

    Pila pilaPrincipal = new Pila();
    Pila pilaSecundaria = new Pila();

    public void registrarPizza(Pizza pizza) {

        pilaPrincipal.push(pizza);
        System.out.println("Pedido registrado.");

    }

    public void deshacer() {

        if (!pilaPrincipal.isEmpty()) {

            Pizza pizza = pilaPrincipal.pop();
            pilaSecundaria.push(pizza);

            System.out.println("Pedido deshecho.");

        } else {

            System.out.println("No hay pedidos para deshacer.");

        }

    }

    public void rehacer() {

        if (!pilaSecundaria.isEmpty()) {

            Pizza pizza = pilaSecundaria.pop();
            pilaPrincipal.push(pizza);

            System.out.println("Pedido rehecho.");

        } else {

            System.out.println("No hay pedidos para rehacer.");

        }

    }

    public void mostrarPedidoActual() {

        Pizza pizza = pilaPrincipal.peek();

        if (pizza != null) {

            pizza.mostrarPizza();

        } else {

            System.out.println("No hay pedidos registrados.");

        }

    }
}

   