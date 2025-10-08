# Instrucciones

### Prerequisitos

* Java 21
![img.png](img.png)
* Maven 3.9.11
![img_1.png](img_1.png)

### Clonar Repositorio
Clonar repositorio :
```
git clone https://github.com/betzy-salas/conex-red-provider.git
```

### Iniciar servicio
Inicialice su servicio
![img_2.png](img_2.png)

### Probar Servicio
Reemplace el puerto, por el número de puerto donde haya iniciado su servicio.
```
curl --location 'http://localhost:{{port}}/provider/charge' \
--header 'Content-Type: application/json' \
--data '{
"transactionId": "tx-001",
"amount": 250.00,
"currency": "MXN",
"userId": "u-001"
}'
```
* Petición exitosa
![img_3.png](img_3.png)

* Petición con error
![img_4.png](img_4.png)

