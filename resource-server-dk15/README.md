# Resource server jdk15 + Spring boot 2.x.x

PARA QUE ESTE PROYECTO funcione debemos encender el proyecto del auth-server-jdk15 😎
Proyecto inicializado desde Claude :3

💡 Con este pequeño proyecto logre corroborar muchas cosas

- En estas version es cierto que si funciona poner key-value(eso si importante es slash `\`)

```shell
security.oauth2.resource.jwt.key-value=-----BEGIN PUBLIC KEY-----\
............................QEAgNi/6sd5LH478hx7bpWq\
-----END PUBLIC KEY-----
```

Al final ya no lo use porque obstaculizaba las pruebas, el objetivo de crear este proyecto era para lograr simular, ENTENDER Y ENCONTRAR como es que antes funcionaba
Obtener informacion adicional en los details COMOO no entendia eso, pero casada con la ide de poner la key estaba probando asi pero no obtuve NADA
Solventando descubri que debia configurarlo correctamente si queria obtener el mismo resultado, para estas versiones se usa

```shell
security.oauth2.resource.user-info-uri=http://localhost:9000/user/me
```

Aca se espcifica el endpoint donde esta la info del user, aca se valida y aparte obtenermos info valiosa que se setea automaticamente en los details permitiendos obtener data!!

```java
  if (principal == null) throw new OAuth2AccessDeniedException();
        OAuth2Authentication oAuth2Authentication = (OAuth2Authentication) principal;
        Authentication authentication = oAuth2Authentication
                .getUserAuthentication();
        Map<String, Object> details = new LinkedHashMap<>();
        if (authentication.getDetails() != null)
            details.putAll((Map<String, Object>) authentication.getDetails());
```

Y en efecto se logra lo que queria probar con eso en mente ya podemos proceder a ver otros temas
