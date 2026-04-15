package com.br.amy;

import com.br.amy.dao.PersonDAO;
import com.br.amy.model.Address;
import com.br.amy.model.Person;
import com.br.amy.model.Phone;
import com.br.amy.util.JPAUtil;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppCadastroPerson {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();
        PersonDAO dao = new PersonDAO(em);

        Scanner sc = new Scanner(System.in);

        int option;

        do {
            System.out.println("\nESCOLHA UMA DAS OPÇÕES ABAIXO:");
            System.out.println("1 ==> PARA CADASTRAR UMA PESSOA");
            System.out.println("2 ==> PARA LISTAR TODAS AS PESSOAS");
            System.out.println("3 ==> PARA LISTAR UMA PESSOA");
            System.out.println("4 ==> PARA ATUALIZAR UMA PESSOA");
            System.out.println("5 ==> PARA DELETAR UMA PESSOA");
            System.out.println("0 ==> PARA FINALIZAR O APP");

            option = sc.nextInt();

            switch (option) {

                case 1:
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String name = sc.nextLine();

                    System.out.print("Idade: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Rua: ");
                    String street = sc.nextLine();

                    System.out.print("Cidade: ");
                    String city = sc.nextLine();

                    Address address = new Address();
                    address.setStreet(street);
                    address.setCity(city);

                    Person person = new Person();
                    person.setName(name);
                    person.setAge(age);
                    person.setAddress(address);

                    List<Phone> phones = new ArrayList<>();

                    System.out.print("Quantos telefones deseja cadastrar? ");
                    int qtd = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < qtd; i++) {
                        System.out.print("Telefone " + (i + 1) + ": ");
                        Phone phone = new Phone();
                        phone.setNumber(sc.nextLine());
                        phone.setPerson(person);
                        phones.add(phone);
                    }

                    person.setPhones(phones);

                    dao.save(person);
                    System.out.println("Pessoa cadastrada com sucesso!");
                    break;

                case 2:
                    List<Person> people = dao.findAll();

                    if (people.isEmpty()) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        people.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    Person p = dao.findById(sc.nextInt());

                    if (p != null) {
                        System.out.println("Nome: " + p.getName());
                        System.out.println("Idade: " + p.getAge());
                        System.out.println("Endereço: " + p.getAddress().getStreet());
                        System.out.println("Cidade: " + p.getAddress().getCity());

                        p.getPhones().forEach(ph ->
                                System.out.println("Telefone: " + ph.getNumber())
                        );
                    } else {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    Person update = dao.findById(sc.nextInt());

                    if (update != null) {
                        sc.nextLine();

                        System.out.print("Novo nome: ");
                        update.setName(sc.nextLine());

                        System.out.print("Nova idade: ");
                        update.setAge(sc.nextInt());
                        sc.nextLine();

                        if (update.getAddress() != null) {

                            System.out.print("Nova rua: ");
                            update.getAddress().setStreet(sc.nextLine());

                            System.out.print("Nova cidade: ");
                            update.getAddress().setCity(sc.nextLine());

                        }

                        System.out.println("Deseja atualizar algum telefone? (S/N)");
                        String resposta = sc.nextLine();

                        if (resposta.equalsIgnoreCase("S")) {

                            boolean continuar = true;

                            while (continuar) {

                                for (int i = 0; i < update.getPhones().size(); i++) {
                                    System.out.println((i + 1) + " - " + update.getPhones().get(i));
                                }

                                System.out.println("Qual telefone deseja atualizar? (Digite o número)");
                                int opcao = sc.nextInt();
                                sc.nextLine();

                                if (opcao > 0 && opcao <= update.getPhones().size()) {

                                    System.out.println("Digite o novo telefone:");
                                    String telefone = sc.nextLine();

                                    Phone novoPhone = new Phone();
                                    novoPhone.setNumber(telefone);

                                    update.getPhones().set(opcao - 1, novoPhone);

                                    System.out.println("Telefone atualizado com sucesso!");
                                } else {
                                    System.out.println("Opção inválida!");
                                }

                                System.out.println("Deseja atualizar outro telefone? (S/N)");
                                String atualizarOutro = sc.nextLine();

                                if (!atualizarOutro.equalsIgnoreCase("S")) {
                                    continuar = false;
                                }
                            }
                        }

                        dao.update(update);
                        System.out.println("Pessoa atualizada com sucesso!");
                    } else {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 5:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    boolean deleted = dao.delete(id);

                    if (deleted) {
                        System.out.println("Pessoa removida com sucesso!");
                    } else {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 0:
                    System.out.println("Finalizando aplicação...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (option != 0);

        sc.close();
        em.close();
        JPAUtil.close();
    }
}

