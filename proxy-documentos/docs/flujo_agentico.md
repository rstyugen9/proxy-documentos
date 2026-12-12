# Flujo agéntico

## Objetivo
Implementar el patrón Proxy en Java para el acceso controlado a un documento costoso, con documentación
(README, UML en SVG e infografía) usando un asistente de IA (Claude) y validación humana.

## Entradas
- Descripción del caso de uso y criterios de aceptación de la actividad.
- Entregables obligatorios (código, README, flujo agéntico, UML en SVG, infografía).
- Infografía de referencia del patrón Proxy (solo como guía).

## Pasos
1. Se leyó el caso de uso y se definió el escenario: lectura de un reglamento protegido por rol.
2. Se diseñaron los roles del patrón: `Documento`, `DocumentoReal`, `DocumentoProxy`, `Principal`.
3. El asistente generó el código Java con nombres y mensajes en español.
4. Se compiló y ejecutó el programa para comprobar las tres solicitudes (denegada, permitida con carga diferida, permitida con reutilización).
5. Se escribieron los diagramas de clases y de secuencia directamente en SVG.
6. Se generó la infografía (definición, funcionamiento, cuándo usarlo, ventajas, limitaciones).
7. Se redactó el README y este documento.
8. El equipo revisó y ajustó todo antes de entregar (ver validación humana).

## Agentes y herramientas
- Claude (asistente de IA): generación de código, SVG, infografía y documentos.
- JDK 21 (compilador y ejecución), Python con Pillow (infografía), Git.

## Archivos generados
- `src/proxy/**.java` (7 clases)
- `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`
- `docs/salida_ejecucion.txt`
- `README.md`, `docs/flujo_agentico.md`

## Validación humana
Marcar al revisar (el equipo debe confirmarlo antes de entregar):
- [ ] Se compiló y ejecutó el código en un equipo propio y la salida coincide con `salida_ejecucion.txt`.
- [ ] Los diagramas SVG se abrieron en el navegador y reflejan el código.
- [ ] La infografía se revisó y se completó el nombre del equipo.
- [ ] El equipo entiende y puede explicar cada clase y el patrón.
- [ ] README y flujo agéntico describen fielmente lo realizado.
