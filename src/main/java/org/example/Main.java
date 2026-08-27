package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        IVehicleRepository repozytorium = new VehicleRepository();
        IUserRepository repozytoriumUserow = new UserRepository();
        Authentication auth = new Authentication(repozytoriumUserow);
        Scanner scanner = new Scanner(System.in);

        boolean systemDziala = true;

        while (systemDziala){
            System.out.println("\n-------== Menu ==-------");
            System.out.println("1. Zaloguj się do systemu");
            System.out.println("2. Zarejestruj się");
            System.out.println("0. Wyjdź z programu");
            System.out.print("Wybierz opcję: ");

            String opcjaStart = scanner.nextLine();

            if(opcjaStart.equals("0")){
                System.out.println("Koniec programu");
                systemDziala = false;
                break;     //////////////////////////////////////
            }else if(opcjaStart.equals("2") == true){
                System.out.println("\n-------== Rejestracja ==-------");
                System.out.print("Podaj nowy login: ");
                String nowyLogin = scanner.nextLine();

                System.out.print("Podaj hasło: ");
                String noweHaslo = scanner.nextLine();

                String hashedHaslo = Authentication.hashPassword(noweHaslo);
                User nowyUser = new User(nowyLogin, hashedHaslo, Role.USER, null);

                if(repozytoriumUserow.addUser(nowyUser)){
                    System.out.println("Konto zostało pomyślnie utworzone");
                }else{
                    System.out.println("Błąd: Użytkownik o takim loginie już istnieje");
                }

                continue;

                /////////////////////////////////////////
            }else if(opcjaStart.equals("1") == false){
                System.out.println("Nieznana opcja, spróbuj ponownie");
                continue;
            }

            System.out.println("\n-------== Logowanie ==-------");

            System.out.print("Podaj login: ");
            String login = scanner.nextLine();

            System.out.print("Podaj hasło: ");
            String haslo = scanner.nextLine();

            User zalogowanyUser = auth.login(login, haslo);

            if(zalogowanyUser == null){
                System.out.println("Błędny login lub hasło\n");
                continue;
            }

            System.out.println("\nSukces: Zalogowano jako " + zalogowanyUser.getLogin() + " ( Rola: " + zalogowanyUser.getRole() + " )");

            boolean czy_petla = true;
            //////////////////////////////////////////////////////////////////////////////////////////////////////
            while(czy_petla){
                if(zalogowanyUser.getRole() == Role.ADMIN){
                    czy_petla = menuAdmina(scanner, repozytorium, repozytoriumUserow);
                }else{
                    czy_petla = menuUzytkownika(scanner, repozytorium, repozytoriumUserow, zalogowanyUser);
                }
            }
            //////////////////////////////////////////////////////////////////////////////////////////////////////
        }
        scanner.close();
    }

    private static boolean menuUzytkownika(Scanner scanner, IVehicleRepository repozytorium, IUserRepository repozytoriumUserow, User user){
        System.out.println("\n-------== wypożyczalnia samochodów ==-------");
        System.out.println("1. Wyświetl moje dane i wypożyczony pojazd");
        System.out.println("2. Wypożycz pojazd");
        System.out.println("3. Zwróć pojazd");
        System.out.println("0. Wyloguj się");
        System.out.print("Wybierz opcję: ");

        String numer = scanner.nextLine();

        switch(numer){
            case "1":
                System.out.println("\n---= Twoje dane =---");
                System.out.println("Login: " + user.getLogin() + " | Rola: " + user.getRole());
                if(user.getRentedVehicleId() != null){
                    Vehicle pojazd = repozytorium.getVehicle(user.getRentedVehicleId());
                    if(pojazd != null){
                        System.out.println("Wypożyczony pojazd: " + pojazd.toString());
                    }else{
                        System.out.println("Błąd: pojazd usunięty z bazy");
                    }
                }else{
                    System.out.println("Stan: Nie masz wypożyczonego pojazdu");
                }
                break;

            case "2":
                if (user.getRentedVehicleId() != null){
                    System.out.println("Błąd: Masz już wypożyczony pojazd");
                    break;
                }
                System.out.println("\n---= Dostępne pojazdy =---");
                for(Vehicle x : repozytorium.getVehicles()){
                    if(x.isRented() == false){
                        System.out.println(x.toString());
                    }
                }

                System.out.print("\nPodaj ID pojazdu do wypożyczenia: ");
                try{
                    int rentId = Integer.parseInt(scanner.nextLine());
                    if(repozytorium.rentVehicle(rentId)){
                        user.setRentedVehicleId(rentId);
                        repozytoriumUserow.update(user); // zapis do pliku users.csv
                        System.out.println("Sukces: Wypożyczono pojazd o ID " + rentId);
                    }else{
                        System.out.println("Błąd: Pojazd nie istnieje lub jest już wypożyczony");
                    }
                }catch(NumberFormatException e){
                    System.out.println("Błąd: ID musi być liczbą całkowitą");
                }
                break;

            case "3":
                if(user.getRentedVehicleId() == null){
                    System.out.println("Błąd: Nie masz aktualnie wypożyczonego pojazdu");
                    break;
                }

                System.out.print("\nCzy potwierdzasz zwrot pojazdu o ID " + user.getRentedVehicleId() + "? ( tak/nie ): ");
                String potwierdzenie = scanner.nextLine();

                if(potwierdzenie.equalsIgnoreCase("tak")){
                    int zwracaneId = user.getRentedVehicleId();
                    if(repozytorium.returnVehicle(zwracaneId)){
                        user.setRentedVehicleId(null);
                        repozytoriumUserow.update(user);
                        System.out.println("Sukces: Zwrócono pojazd o ID " + zwracaneId);
                    }else{
                        System.out.println("Błąd: Wystąpił problem ze zwrotem pojazdu w bazie");
                    }
                }else{
                    System.out.println("Anulowano zwrot pojazdu");
                }
                break;

            case "0":
                System.out.println("Wylogowano pomyślnie");
                return false;

            default:
                System.out.println("Nieznana opcja, Spróbuj ponownie");
        }
        return true;
    }

    private static boolean menuAdmina(Scanner scanner, IVehicleRepository repozytorium, IUserRepository repozytoriumUserow){
        System.out.println("\n-------== Menu admina ==-------");
        System.out.println("1. Wyświetl listę wszystkich samochodów");
        System.out.println("2. Dodaj nowy pojazd");
        System.out.println("3. Usuń pojazd");
        System.out.println("4. Wyświetl listę użytkowników i ich pojazdy");
        System.out.println("5. Usuń użytkownika");
        System.out.println("0. Wyloguj się");
        System.out.print("Wybierz opcję: ");

        String numer = scanner.nextLine();

        switch (numer){
            case "1":
                System.out.println("\n---= Lista pojazdów =---");
                List<Vehicle> listaPoj = repozytorium.getVehicles();

                if(listaPoj.isEmpty()){
                    System.out.println("Brak pojazdów w systemie");
                }else{
                    for(Vehicle x : listaPoj){
                        System.out.println(x.toString());
                    }
                }
                break;

            case "2":
                System.out.println("\n---= Dodawanie pojazdu =---");
                try {
                    System.out.print("Podaj ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    if(repozytorium.getVehicle(id) != null){
                        System.out.println("Błąd: Pojazd o takim ID już istnieje");
                        break;
                    }

                    System.out.print("Podaj markę: ");
                    String brand = scanner.nextLine();

                    System.out.print("Podaj model: ");
                    String model = scanner.nextLine();

                    System.out.print("Podaj rok: ");
                    int year = Integer.parseInt(scanner.nextLine());

                    System.out.print("Podaj cenę: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    System.out.print("Czy to motocykl? ( tak/nie ): ");
                    String czyMotor = scanner.nextLine();

                    if(czyMotor.equalsIgnoreCase("tak")){
                        System.out.print("Podaj kategorię motocykla (A, A1, A2, AM, B): ");
                        String category = scanner.nextLine();
                        try {
                            MotorcycleCategory motorEnum = MotorcycleCategory.valueOf(category.toUpperCase());
                            repozytorium.add(new Motorcycle(id, brand, model, year, price, false, motorEnum));
                            System.out.println("Sukces: Motor dodany");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Błąd: Podano nieznaną kategorię");

                        }
                    }else{
                        repozytorium.add(new Car(id, brand, model, year, price, false));
                        System.out.println("Sukces: Samochod dodany");
                    }

                }catch(NumberFormatException e){
                    System.out.println("Błąd: Nieodpowiednia cyfra");
                }
                break;

            case "3":
                System.out.print("\nPodaj ID pojazdu do usunięcia: ");
                try{
                    int usuwaneId = Integer.parseInt(scanner.nextLine());
                    if(repozytorium.remove(usuwaneId)){
                        System.out.println("Sukces: Usunięto pojazd o ID " + usuwaneId);
                    }else{
                        System.out.println("Błąd: Pojazd o takim ID nie istnieje");
                    }
                }catch(NumberFormatException e){
                    System.out.println("Błąd: Nieodpowiednie ID");
                }
                break;

            case "4":
                System.out.println("\n---= Lista użytkowników =---");
                List<User> ListaUserow = repozytoriumUserow.getUsers();
                if(ListaUserow.isEmpty()){
                    System.out.println("Brak użytkowników w systemie");
                }else{
                    for(User x : ListaUserow){
                        System.out.print("Login: " + x.getLogin() + " | Rola: " + x.getRole() + " | Wypożyczone: ");
                        if(x.getRentedVehicleId() != null){
                            Vehicle pojazd = repozytorium.getVehicle(x.getRentedVehicleId());
                            if(pojazd != null){
                                System.out.println(pojazd.getBrand() + " " + pojazd.getModel() + " (ID: " + pojazd.getId() + ")");
                            }else{
                                System.out.println("Nieznany pojazd (ID: " + x.getRentedVehicleId() + ")");
                            }
                        }else{
                            System.out.println("Brak");
                        }
                    }
                }
                break;
            case "5":

                System.out.print("\nPodaj login użytkownika do usunięcia: ");
                String loginDoUsuniecia = scanner.nextLine();

                User sprawdzanyUser = repozytoriumUserow.getUser(loginDoUsuniecia);

                if(sprawdzanyUser == null){
                    System.out.println("Błąd: Taki użytkownik nie istnieje");
                }else if(sprawdzanyUser.getRentedVehicleId() != null){
                    System.out.println("Błąd: Użytkownik ma wypożyczony pojazd (ID: " + sprawdzanyUser.getRentedVehicleId() + " )");
                }else if(sprawdzanyUser.getRole() == Role.ADMIN){
                    System.out.println("Błąd: Nie można usunąć konta administratora");
                }else{
                    if(repozytoriumUserow.removeUser(loginDoUsuniecia)){
                        System.out.println("Sukces: Usunięto użytkownika " + loginDoUsuniecia);
                    }
                }
                break;

            case "0":
                System.out.println("Pomyslnie wylogowano");
                return false;

            default:
                System.out.println("Nieznana opcja, Spróbuj ponownie");
        }
        return true;
    }
}