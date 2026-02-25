#Pasos

Antes de iniciar el proyecto copiar la llave generada por el auth-server con jdk15
y pegarla en el bean sino estara dando error 401, la configuracion del yml da igual si se pone o se quita XD
al final el Bean hace la magia
Interesante que si queremos probrar que pida token solo es de configurar el cliente y el ira al endpoint
pero eso ya es otra cosa.. que ni probe pero si lo lei entre tanta info


Por cierto al inicio pense que solo poniendo el string de la llave publica en `key-value` habia funcionado
pero nooo al final el que esta haciendo que funcione es el JwtDecoderConfig xd

---------
NOTAS: Para estas pruebas estaba buscando una alternativa 🙌 una manera de lograr el mismo compartimiento aunque la version de spring boot fuesen diferentes
Claro no hay retro compatibilidad entre la 2.x.x y la 3.x.x pero encontre una manera de simular manualmente ese mismo compartamiento
Siguen Claude eso se logra con un Bean asi que aca lo puse a prueba ✅
Igual aca cabe recalcar las siguientes cosas

- Usar el auth-server jdk15 pa estas pruebas
- Cuando se levante el auth-server actualizar el `src/main/resources/public.key` 
- Aca usamos `public-key-location: classpath:public.key` simulando el mismo escenario que tenemos ahorita en las pruebas
- Por esa misma razon es que esta comentado el `JwtDecoderConfig`
- La configuracion esta en `SecurityConfigg` si doble G 🤣 pues paso algo gracioso en la dependencia del oauth se llama igual la clase, entonces ese Bean `SecurityConfig` Tenia conflictos al crearse me sobreescribia la seguridad entonces dejaba de tener la funcionalidad de las rutas publicas, pero eso fue solo por el bean comentado xd obvio al ponerme a probrar y que tendria que modificar toda esa config ya comentamos la dependencia pa que funcione, pero mejor dejar documentado el porque lo deje asi :3
- TODA LA MAGIA ya se encarga de hacerla en Bean `public Converter<Jwt, AbstractAuthenticationToken> jwtAuthenticationConverter()` llenar los details
- Como estamos en una version mas actualizada de spring boot (3.x.x) aca el Principal es un objeto diferente por lo que aca se accede asi
```java
 JwtAuthenticationToken auth = (JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        HashMap<String, Object> userInfo = (HashMap<String, Object>) auth.getDetails();
```

Para finalizar si queremos probrar el endpoint solo necesitamos :
Generar token bruno

```shell
curl --request POST \
  --url http://localhost:9000/oauth/token \
  --header 'Authorization: Basic YWdyZWVtZW50LXNlcnZpY2U6c2VjcmV0' \
  --header 'content-type: application/x-www-form-urlencoded' \
  --data grant_type=password \
  --data username=admin \
  --data password=password
```

probar en bruno el endpoint 
```shell
curl --request GET \
  --url http://127.0.0.1:8080/v1/hotel/profile \
  --header 'Authorization: Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.....'
```

Ejemplo de respuesta
```text
user_name : admin
scope : [read, write]
exp : 2026-02-25T05:32:20Z
iat : 2026-02-25T05:32:19Z
authorities : [ROLE_ADMIN, ROLE_USER]
jti : 319e52cd-4b7c-456d-8c0c-ee71bb6a7edd
client_id : agreement-service
admin
valor de prueba
remoteAddress=127.0.0.1, tokenType=BearertokenValue=<TOKEN>
hola
success
admin
⚠️⚠️ admin
```