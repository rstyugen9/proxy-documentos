# Patrón Proxy: acceso controlado a un documento costoso

## Problema y caso de uso
Una institución guarda un **Reglamento académico** confidencial. Cargarlo es costoso (archivo pesado) y solo
pueden leerlo usuarios con rol **DOCENTE** o superior. Si cada cliente creara el documento directamente,
se cargaría aunque el usuario no tuviera permiso y la regla de acceso quedaría repetida en muchos lugares.

El cliente (`Principal`) usa una interfaz común (`Documento`). Un **proxy** verifica el permiso, crea el
documento real solo cuando se autoriza y se necesita, y lo reutiliza en lecturas posteriores.

## Patrón aplicado: Proxy (estructural)
Combina un **proxy de protección** (permisos) y un **proxy virtual** (carga diferida con reutilización).

| Rol del patrón | Clase |
|---|---|
| Subject | `Documento` (interfaz) |
| RealSubject | `DocumentoReal` |
| Proxy | `DocumentoProxy` |
| Client | `Principal` |

Clases de apoyo: `PoliticaAcceso` (regla de acceso), `Usuario` y `Rol`.

## Qué centraliza el proxy y cuánto cuesta
**Control centralizado:** la regla de acceso vive en un solo lugar (`DocumentoProxy` + `PoliticaAcceso`).
El objeto real no conoce permisos y el cliente no los repite. Además decide *cuándo* se crea el recurso:
una solicitud denegada nunca dispara la carga costosa.

**Costo de la capa adicional:** más clases e indirección, y un salto extra en cada llamada. La primera lectura
autorizada sigue pagando la carga. En este diseño el recurso se mantiene en memoria una vez cargado.

**Costo de una política mal definida:** si es demasiado estricta bloquea a quien sí debe leer; si es laxa
expone información confidencial. Como todo pasa por el proxy, un error en la política afecta a *todos* los
clientes a la vez. Por eso la regla está aislada en `PoliticaAcceso` para poder probarla y corregirla.

## Estructura de carpetas
```
proxy-documentos/
├── src/proxy/
│   ├── app/Principal.java            # cliente y demostración
│   ├── modelo/{Rol,Usuario}.java
│   ├── politica/PoliticaAcceso.java
│   └── servicio/{Documento,DocumentoReal,DocumentoProxy}.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   ├── salida_ejecucion.txt
│   └── uml/{diagrama_clases.svg,diagrama_secuencia.svg}
└── README.md
```

## Requisitos
- JDK 17 o superior (probado con JDK 21).

## Cómo ejecutar
Desde la raíz del repositorio:
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out proxy.app.Principal
```
En Windows (PowerShell):
```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dstdout.encoding=UTF-8 -cp out proxy.app.Principal
```

## Qué demuestra la ejecución
1. **Denegada:** Luis (INVITADO) no puede leer; el documento real **no se crea**.
2. **Permitida + carga diferida:** Marta (DOCENTE) lee; el proxy crea `DocumentoReal` por primera vez.
3. **Permitida + reutilización:** Carlos (ADMINISTRADOR) lee; se reutiliza la instancia ya cargada.

La salida completa está en `docs/salida_ejecucion.txt`.

## Documentación
- UML: `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`
- Flujo de trabajo asistido: `docs/flujo_agentico.md`
- Infografía: `docs/infografia_patron.png`
