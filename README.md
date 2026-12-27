# API tests with REST Assured

Practice API tests, written in Java with REST Assured and TestNG, for the public
[FakeStore API](https://fakestoreapi.com).

## What is tested

| Class | Tests | What they check |
|---|---|---|
| `APIChainProdTest` | 1 | A chain: list the products, take the fourth, read it, change its title, delete it |
| `FSCartTest` | 5 | Read one cart, read all carts, add, update and delete a cart |
| `FSProdTest` | 1 | List the products, then read the first one by its id |

FakeStore only pretends to save changes, so the tests don't alter anything.

## Run them

You need a JDK (17 or newer), [Maven](https://maven.apache.org/install.html) and an internet connection.

```bash
git clone https://github.com/ParthGawli37/ITV-Maven-APItest.git
cd ITV-Maven-APItest
mvn test
```

This runs all 7 tests. In Eclipse, right-click a class and choose **Run As > TestNG Test**. `testng.xml` runs only
`APIChainProdTest`.

**Known problem:** `FSProdTest` fails when you run it alone. The address in `config.properties` already ends in
`/products`, and the test adds `products` again. In the full run it passes, because `APIChainProdTest` runs first and
sets the right address.

## Where things are

| Path | What it holds |
|---|---|
| `src/test/java/tests` | The tests |
| `src/test/java/utils/ConfigReader.java` | Reads the address from `config.properties` |
| `src/test/resources/config.properties` | The API address used by `FSProdTest` |
| `test-output` | TestNG reports from earlier runs in Eclipse |

For a larger set of tests on the same API, see
[FakeStore-API-Automation](https://github.com/ParthGawli37/FakeStore-API-Automation).
