package com.medicinaquest.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102A43)
private val Teal = Color(0xFF20B7C9)
private val Gold = Color(0xFFE4B64F)
private val Pale = Color(0xFFF3F7FA)
private val Ink = Color(0xFF233746)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("mq_progress", Context.MODE_PRIVATE)
        setContent { MedicinaQuestApp(prefs) }
    }
}

data class Lesson(val title: String, val duration: String, val body: String, val clinical: String, val question: String, val options: List<String>, val correct: Int, val explanation: String)
data class UnitLevel(val title: String, val subtitle: String, val lessons: List<Lesson>)

private val levels = listOf(
    UnitLevel("Fundamentos de biología celular", "La célula como unidad estructural y funcional", listOf(
        Lesson("La célula y la teoría celular", "12 min", "La célula es la unidad mínima de organización biológica capaz de mantener un metabolismo, responder al entorno y reproducirse. La teoría celular establece que los organismos están formados por una o más células, que la célula es la unidad básica de estructura y función y que toda célula procede de otra célula preexistente. Estas ideas conectan la observación microscópica con la comprensión de tejidos, órganos y enfermedad.\n\nLas células comparten componentes fundamentales: membrana plasmática, citoplasma, material genético y ribosomas. Sin embargo, difieren en tamaño, forma, especialización y organización interna. Las células procariotas carecen de núcleo delimitado por membrana; las eucariotas compartimentalizan funciones en orgánulos. En el organismo humano, las células eucariotas se especializan mediante cambios coordinados en la expresión génica.", "La pérdida de organización celular, la alteración de la comunicación y los defectos de proliferación son rasgos comunes a múltiples enfermedades. Comprender la célula permite interpretar desde una anemia por alteración de membrana hasta una neoplasia por desregulación del ciclo celular.", "¿Cuál afirmación corresponde a la teoría celular?", listOf("Las células surgen espontáneamente de materia inerte", "Toda célula procede de otra célula preexistente", "Todos los organismos tienen una sola célula", "El material genético solo existe en el núcleo"), 1, "La continuidad celular se expresa en que toda célula deriva de otra célula. La teoría celular no afirma que todos los organismos sean unicelulares."),
        Lesson("Procariotas y eucariotas", "14 min", "La organización procariota se caracteriza por la ausencia de un núcleo rodeado por envoltura nuclear. El ADN se localiza en una región denominada nucleoide y suele organizarse en un cromosoma circular, aunque existen excepciones. Los ribosomas sintetizan proteínas y la membrana plasmática participa en procesos metabólicos esenciales.\n\nEn las células eucariotas, el ADN nuclear está separado del citoplasma por una envoltura con poros. El sistema de endomembranas y los orgánulos permiten compartimentalizar procesos: síntesis y modificación de proteínas, producción de ATP, digestión intracelular y regulación del calcio. Esta compartimentalización aumenta el control espacial y temporal de las reacciones.", "Las bacterias son procariotas y constituyen blancos de antibióticos que afectan estructuras o procesos distintos de los humanos. La selectividad terapéutica depende de diferencias moleculares entre células bacterianas y humanas.", "¿Qué estructura delimita el material genético nuclear en una célula eucariota?", listOf("Pared celular", "Envoltura nuclear", "Membrana mitocondrial externa", "Cápsula"), 1, "La envoltura nuclear separa el nucleoplasma del citoplasma y regula el intercambio mediante complejos de poro nuclear.")
    )),
    UnitLevel("Bioquímica celular", "Moléculas que sostienen la vida", listOf(
        Lesson("Agua, iones y pH", "15 min", "El agua es el principal componente del medio intracelular y extracelular. Su polaridad y capacidad para formar puentes de hidrógeno explican su elevado poder disolvente, su participación en interacciones moleculares y su contribución a la estabilidad térmica. Los iones sodio, potasio, calcio, cloruro, magnesio y fosfato cumplen funciones osmóticas, eléctricas, estructurales y catalíticas.\n\nEl pH expresa la actividad de los protones en solución. Las proteínas pueden cambiar su carga y conformación según el pH, modificando su actividad. Los sistemas amortiguadores limitan variaciones bruscas; en fisiología humana destacan bicarbonato, fosfato y proteínas.", "La distribución desigual de sodio y potasio a ambos lados de la membrana contribuye al potencial de membrana. Las alteraciones del potasio extracelular pueden modificar la excitabilidad neuromuscular y cardíaca.", "¿Qué propiedad del agua favorece la disolución de iones?", listOf("Su carácter apolar", "Su polaridad", "Su incapacidad de formar puentes de hidrógeno", "Su insolubilidad"), 1, "La distribución desigual de cargas en la molécula de agua permite interacciones electrostáticas con iones y moléculas polares."),
        Lesson("Proteínas y enzimas", "18 min", "Las proteínas son polímeros de aminoácidos unidos por enlaces peptídicos. La secuencia primaria condiciona el plegamiento y la estructura tridimensional, que determina buena parte de su función. Se describen niveles estructurales primario, secundario, terciario y, en proteínas multiméricas, cuaternario. Las interacciones no covalentes y los puentes disulfuro contribuyen a estabilizar la conformación.\n\nLas enzimas son catalizadores biológicos que disminuyen la energía de activación sin modificar el equilibrio termodinámico de la reacción. Su actividad depende de temperatura, pH, concentración de sustrato, cofactores y reguladores. La inhibición competitiva aumenta la concentración aparente de sustrato necesaria para alcanzar una velocidad dada; la inhibición no competitiva pura reduce la velocidad máxima.", "Las enzimas plasmáticas pueden servir como biomarcadores de lesión tisular. Su interpretación requiere considerar especificidad, distribución tisular, cinética de liberación y contexto clínico.", "¿Qué efecto tiene una enzima sobre la energía de activación?", listOf("La aumenta", "La disminuye", "Cambia el equilibrio final", "Se consume de forma irreversible"), 1, "La enzima acelera la reacción al disminuir la energía de activación; no altera el equilibrio ni se consume estequiométricamente.")
    )),
    UnitLevel("Membrana plasmática", "Barrera dinámica y comunicación", listOf(
        Lesson("Modelo de mosaico fluido", "17 min", "La membrana plasmática es una bicapa lipídica con proteínas integrales y periféricas, colesterol y carbohidratos asociados a lípidos y proteínas. Los fosfolípidos son anfipáticos: sus cabezas polares interactúan con el medio acuoso y sus colas hidrofóbicas se orientan hacia el interior de la bicapa. La membrana es asimétrica y dinámica; sus componentes pueden desplazarse lateralmente, aunque su movilidad está regulada por anclajes y microdominios.\n\nLas proteínas de membrana funcionan como canales, transportadores, receptores, enzimas y moléculas de adhesión. El colesterol modula la fluidez y permeabilidad según la temperatura y composición lipídica. El glucocálix participa en protección, reconocimiento y adhesión celular.", "Alteraciones de proteínas de membrana pueden causar enfermedades hereditarias. Por ejemplo, defectos en canales iónicos modifican la excitabilidad y el transporte epitelial.", "¿Qué región de los fosfolípidos se orienta hacia el interior de la bicapa?", listOf("Cabezas hidrofílicas", "Colas hidrofóbicas", "Cadenas de carbohidratos", "Ribosomas"), 1, "Las colas hidrofóbicas quedan enfrentadas en el interior de la bicapa, alejadas del agua."),
        Lesson("Transporte a través de membrana", "20 min", "El transporte pasivo ocurre a favor del gradiente electroquímico y no requiere aporte directo de energía metabólica. Incluye difusión simple, difusión facilitada por canales o transportadores y ósmosis. La difusión facilitada es específica y puede saturarse cuando los transportadores alcanzan su capacidad máxima.\n\nEl transporte activo desplaza sustancias contra su gradiente y requiere energía. La Na+/K+-ATPasa utiliza ATP para expulsar tres iones sodio e introducir dos iones potasio por ciclo. El transporte activo secundario aprovecha la energía almacenada en un gradiente previamente establecido, como el cotransporte sodio-glucosa. La endocitosis y exocitosis permiten mover material en vesículas.", "La absorción intestinal de glucosa utiliza cotransporte con sodio en la membrana apical de enterocitos y salida facilitada hacia la sangre por la membrana basolateral.", "¿Cuántos iones Na+ expulsa la Na+/K+-ATPasa por ciclo?", listOf("Uno", "Dos", "Tres", "Cuatro"), 2, "La bomba expulsa tres sodios e introduce dos potasios por cada ATP hidrolizado.")
    )),
    UnitLevel("Orgánulos y tráfico intracelular", "Compartimentalización funcional", listOf(
        Lesson("Retículo endoplasmático y Golgi", "18 min", "El retículo endoplasmático rugoso contiene ribosomas asociados y participa en la síntesis de proteínas destinadas a secreción, membranas y ciertos compartimentos. Las proteínas ingresan al lumen o se insertan en la membrana mientras se sintetizan; allí comienzan procesos de plegamiento y modificaciones. El retículo endoplasmático liso interviene en síntesis de lípidos, metabolismo de sustancias y almacenamiento de calcio, con funciones variables según el tipo celular.\n\nEl aparato de Golgi recibe proteínas y lípidos, los modifica, clasifica y empaqueta en vesículas. La polaridad cis-trans organiza el tránsito: la cara cis recibe material y la red trans participa en la distribución hacia destinos específicos.", "Los hepatocitos poseen abundante retículo endoplasmático liso por su participación en metabolismo y biotransformación de compuestos. Las células secretoras de proteínas desarrollan retículo rugoso y Golgi prominentes.", "¿Cuál es una función principal del aparato de Golgi?", listOf("Replicar ADN", "Clasificar y distribuir proteínas", "Producir el huso mitótico", "Generar potencial de acción"), 1, "El Golgi modifica, clasifica y dirige proteínas y lípidos hacia sus destinos celulares."),
        Lesson("Mitocondrias y lisosomas", "19 min", "Las mitocondrias poseen doble membrana. La membrana interna forma crestas y contiene la cadena de transporte de electrones y la ATP sintasa. La matriz alberga enzimas del ciclo de Krebs, ADN mitocondrial y ribosomas propios. La fosforilación oxidativa acopla el transporte electrónico al bombeo de protones; el retorno de protones a través de ATP sintasa impulsa la síntesis de ATP.\n\nLos lisosomas contienen hidrolasas ácidas que degradan macromoléculas y material incorporado por endocitosis o autofagia. Su pH interno favorece la actividad enzimática y limita la actividad de estas enzimas en el citosol.", "La disfunción mitocondrial puede afectar tejidos con alta demanda energética, como músculo y sistema nervioso. Los defectos lisosomales producen enfermedades de depósito por acumulación de sustratos no degradados.", "¿Dónde se localiza la cadena respiratoria mitocondrial?", listOf("Membrana externa", "Membrana interna", "Matriz nuclear", "Lisosoma"), 1, "Los complejos de la cadena de transporte de electrones se encuentran en la membrana mitocondrial interna.")
    )),
    UnitLevel("Citoesqueleto y movimiento", "Forma, transporte y división", listOf(
        Lesson("Microfilamentos, filamentos intermedios y microtúbulos", "18 min", "El citoesqueleto es una red dinámica que mantiene la forma celular, organiza orgánulos, permite transporte intracelular y participa en división y movimiento. Los microfilamentos de actina intervienen en contracción, migración y citocinesis. Los filamentos intermedios aportan resistencia mecánica y varían según el tejido; las queratinas son características de epitelios.\n\nLos microtúbulos están formados por tubulina alfa y beta y presentan polaridad. Funcionan como vías para motores moleculares, organizan el huso mitótico y forman el armazón de cilios y flagelos. Su dinámica de polimerización y despolimerización es esencial para la función celular.", "Los defectos de cilios pueden alterar el aclaramiento mucociliar y la función reproductiva. Los filamentos intermedios también se utilizan como marcadores de diferenciación en patología.", "¿Qué componente forma el huso mitótico?", listOf("Microtúbulos", "Colágeno extracelular", "Glucógeno", "Fosfolípidos"), 0, "El huso mitótico está constituido principalmente por microtúbulos y proteínas asociadas."),
        Lesson("Uniones celulares y matriz extracelular", "16 min", "Las células de los tejidos se conectan mediante uniones especializadas. Las uniones estrechas regulan el paso paracelular; las uniones adherentes y desmosomas proporcionan adhesión mecánica; las uniones comunicantes permiten el paso de pequeñas moléculas e iones entre células. En epitelios, los hemidesmosomas anclan células a la lámina basal.\n\nLa matriz extracelular contiene colágeno, elastina, proteoglucanos, glucoproteínas y agua. No es un soporte inerte: transmite señales mecánicas y bioquímicas que influyen en migración, proliferación, diferenciación y reparación.", "La alteración de uniones epiteliales puede comprometer barreras. Cambios en matriz extracelular participan en fibrosis, cicatrización e invasión tumoral.", "¿Qué unión permite comunicación directa entre citoplasmas vecinos?", listOf("Desmosoma", "Unión comunicante", "Hemidesmosoma", "Unión estrecha"), 1, "Las uniones comunicantes forman canales intercelulares que permiten el intercambio de iones y moléculas pequeñas.")
    )),
    UnitLevel("Núcleo y genoma", "Almacenamiento y organización genética", listOf(
        Lesson("Cromatina y cromosomas", "18 min", "El núcleo contiene la mayor parte del ADN de la célula eucariota. El ADN se asocia con histonas y otras proteínas para formar cromatina. El nucleosoma consiste en ADN enrollado alrededor de un octámero de histonas. La cromatina puede presentar estados relativamente accesibles o compactos, relacionados con la regulación de la transcripción.\n\nDurante la división celular, la cromatina se condensa en cromosomas visibles. Cada cromosoma duplicado está formado por dos cromátidas hermanas unidas por regiones de cohesión. La organización tridimensional del genoma facilita o restringe contactos entre regiones reguladoras y genes.", "Las alteraciones en número o estructura cromosómica pueden producir síndromes genéticos, infertilidad o contribuir a procesos neoplásicos.", "¿Qué unidad estructural básica forma la cromatina?", listOf("Nucleosoma", "Ribosoma", "Lisosoma", "Centríolo"), 0, "El nucleosoma está constituido por ADN asociado a un octámero de histonas."),
        Lesson("Replicación y reparación del ADN", "21 min", "La replicación del ADN es semiconservativa: cada molécula hija conserva una hebra parental y sintetiza una nueva. La helicasa separa las hebras; las primasas generan cebadores; las ADN polimerasas incorporan nucleótidos en dirección 5’ a 3’. Una hebra se sintetiza de forma continua y la otra en fragmentos de Okazaki, posteriormente unidos por ligasa.\n\nLa fidelidad depende de selección de bases, corrección de pruebas y sistemas de reparación. La reparación por escisión de bases corrige lesiones pequeñas; la escisión de nucleótidos elimina segmentos con distorsiones voluminosas; la reparación de errores de apareamiento corrige fallos posteriores a la replicación. Las roturas de doble cadena pueden repararse por recombinación homóloga o unión de extremos no homólogos.", "La acumulación de daño genómico y fallos de reparación aumenta la inestabilidad cromosómica y puede favorecer carcinogénesis. Algunas terapias antineoplásicas explotan vulnerabilidades de reparación del ADN.", "¿En qué dirección sintetizan ADN las ADN polimerasas?", listOf("3’ a 5’", "5’ a 3’", "En ambas direcciones", "Sin polaridad"), 1, "Las ADN polimerasas añaden nucleótidos al extremo 3’-OH, por lo que la nueva hebra crece 5’ a 3’. ")
    )),
    UnitLevel("Expresión génica", "Del ADN a la función celular", listOf(
        Lesson("Transcripción y procesamiento del ARN", "20 min", "La transcripción copia información de una hebra molde de ADN en ARN. La ARN polimerasa reconoce regiones promotoras y sintetiza ARN en dirección 5’ a 3’. En eucariotas, el transcrito primario de muchos genes codificantes se procesa mediante adición de caperuza 5’, corte y empalme de intrones y exones, y poliadenilación 3’.\n\nEl splicing alternativo permite que un mismo gen origine distintas isoformas de ARN y proteínas. Los ARN no codificantes, incluidos microARN y ARN largos no codificantes, participan en regulación de expresión, estabilidad del ARN y organización nuclear.", "Las variantes que alteran sitios de splicing pueden producir proteínas anómalas y causar enfermedades hereditarias. La expresión génica también explica por qué células con el mismo genoma adquieren funciones diferentes.", "¿Qué proceso elimina intrones del pre-ARNm?", listOf("Traducción", "Splicing", "Replicación", "Glicosilación"), 1, "El splicing elimina intrones y une exones para generar un ARN mensajero maduro."),
        Lesson("Traducción y síntesis proteica", "19 min", "La traducción convierte la secuencia de codones del ARN mensajero en una secuencia de aminoácidos. El ribosoma coordina el reconocimiento entre codón y anticodón mediante ARN de transferencia. La iniciación establece el marco de lectura; la elongación incorpora aminoácidos mediante enlaces peptídicos; la terminación ocurre cuando un codón de parada es reconocido por factores de liberación.\n\nLa síntesis comienza en el citosol. Las proteínas destinadas a secreción, membrana o ciertos orgánulos pueden dirigirse mediante secuencias señal y reconocimiento por partículas específicas. El plegamiento, las modificaciones postraduccionales y el control de calidad determinan la proteína funcional.", "Antibióticos como tetraciclinas y macrólidos interfieren con la traducción bacteriana mediante diferencias entre ribosomas procariotas y eucariotas. La toxicidad selectiva no es absoluta y depende del fármaco.", "¿Qué molécula transporta aminoácidos al ribosoma?", listOf("ADN polimerasa", "ARN de transferencia", "ARN ribosomal solamente", "Colesterol"), 1, "El ARN de transferencia lleva aminoácidos y reconoce codones mediante su anticodón.")
    )),
    UnitLevel("Regulación de la expresión génica", "Control molecular de la identidad celular", listOf(
        Lesson("Regulación epigenética", "18 min", "La epigenética estudia cambios heredables durante divisiones celulares en la actividad génica que no requieren modificar la secuencia de ADN. Entre los mecanismos destacan metilación del ADN, modificaciones de histonas y remodelación de cromatina. Estas marcas pueden favorecer estados de cromatina más accesibles o compactos, aunque su efecto depende del contexto y de la región genómica.\n\nLa regulación epigenética participa en diferenciación, desarrollo, impronta genómica y respuesta ambiental. No debe interpretarse como un mecanismo aislado: interactúa con factores de transcripción, señales celulares y organización tridimensional del genoma.", "Alteraciones epigenéticas se observan en cáncer y enfermedades del desarrollo. Algunas terapias epigenéticas modifican enzimas que escriben, leen o eliminan marcas de cromatina.", "¿Cuál es un mecanismo epigenético?", listOf("Metilación del ADN", "Cambio obligatorio de la secuencia codificante", "Traducción ribosomal", "Difusión simple"), 0, "La metilación del ADN puede modificar la actividad transcripcional sin cambiar la secuencia de nucleótidos."),
        Lesson("Señalización celular y receptores", "20 min", "Las células detectan señales mediante receptores de membrana o intracelulares. Los receptores acoplados a proteína G, receptores tirosina cinasa y canales regulados por ligando activan rutas de transducción. Los segundos mensajeros, como AMPc, calcio e IP3, amplifican y distribuyen señales. La respuesta depende del tipo celular, repertorio de receptores, intensidad y duración del estímulo.\n\nLa señalización puede modificar actividad enzimática, expresión génica, metabolismo, secreción, movimiento o supervivencia. Los mecanismos de terminación —degradación de segundos mensajeros, desfosforilación e internalización de receptores— evitan respuestas persistentes no apropiadas.", "La activación constitutiva de receptores o proteínas de señalización puede contribuir al crecimiento tumoral. Los receptores también son blancos terapéuticos de anticuerpos y moléculas pequeñas.", "¿Qué función cumplen los segundos mensajeros?", listOf("Almacenar ADN", "Transmitir y amplificar señales intracelulares", "Formar la bicapa lipídica", "Degradar cromosomas"), 1, "Los segundos mensajeros propagan y amplifican la señal iniciada por un receptor." )
    )),
    UnitLevel("Ciclo celular y muerte celular", "Proliferación, control y destino", listOf(
        Lesson("Ciclo celular y puntos de control", "20 min", "El ciclo celular comprende G1, S, G2 y fase M. Durante G1 la célula crece y evalúa condiciones; en S replica el ADN; en G2 prepara la mitosis; en M separa cromosomas y divide el citoplasma. Algunas células entran en G0, un estado de quiescencia reversible o persistente según el tipo celular.\n\nLas ciclinas y quinasas dependientes de ciclina coordinan las transiciones. Los puntos de control verifican integridad del ADN, replicación y unión de cromosomas al huso. La proteína p53 puede detener el ciclo o favorecer respuestas frente a daño genómico.", "La pérdida de control del ciclo celular es un rasgo central del cáncer. Muchos tratamientos antineoplásicos afectan procesos de replicación o división, con efectos también sobre tejidos normales proliferativos.", "¿En qué fase se replica el ADN?", listOf("G1", "S", "G2", "M"), 1, "La fase S corresponde a la síntesis de ADN y duplicación del material genético."),
        Lesson("Mitosis y meiosis", "18 min", "La mitosis distribuye cromátidas hermanas en dos núcleos hijos genéticamente equivalentes, salvo mutaciones o errores. Incluye profase, prometafase, metafase, anafase y telofase, seguida de citocinesis. El huso mitótico se une a cinetocoros y genera fuerzas que separan cromosomas.\n\nLa meiosis ocurre en células germinales y comprende dos divisiones después de una sola replicación del ADN. La meiosis I separa cromosomas homólogos y permite recombinación; la meiosis II separa cromátidas hermanas. El resultado habitual son células haploides genéticamente diversas.", "Errores de segregación cromosómica pueden originar aneuploidías. La comprensión de meiosis permite interpretar mecanismos de alteraciones cromosómicas y reproducción.", "¿Qué se separa durante la anafase de mitosis?", listOf("Cromátidas hermanas", "Cromosomas homólogos emparejados", "Nucleosomas", "Membranas lisosomales"), 0, "En anafase mitótica se separan cromátidas hermanas hacia polos opuestos."),
        Lesson("Apoptosis y otras formas de muerte celular", "20 min", "La apoptosis es una forma regulada de muerte celular caracterizada por activación de caspasas, condensación de cromatina, fragmentación nuclear y formación de cuerpos apoptóticos que suelen ser fagocitados sin inflamación intensa. La vía intrínseca responde a señales internas y está regulada por proteínas de la familia BCL-2; la vía extrínseca se inicia mediante receptores de muerte. Ambas convergen en caspasas ejecutoras.\n\nLa necrosis suele asociarse con pérdida de integridad de membrana y respuesta inflamatoria. Otras formas reguladas, como necroptosis, piroptosis y ferroptosis, tienen mecanismos moleculares propios. La autofagia es un proceso de reciclaje intracelular que puede favorecer supervivencia o participar en muerte según contexto.", "La apoptosis insuficiente puede facilitar supervivencia de células dañadas; la apoptosis excesiva contribuye a lesión tisular. La inflamación y muerte celular regulada son relevantes en infecciones y enfermedades degenerativas.", "¿Qué enzimas ejecutan la apoptosis?", listOf("Caspasas", "Amilasas", "Lipasas digestivas", "ADN ligasas exclusivamente"), 0, "Las caspasas iniciadoras y ejecutoras organizan la cascada proteolítica de la apoptosis.")
    )),
    UnitLevel("Diferenciación y comunicación tisular", "De la célula al organismo", listOf(
        Lesson("Diferenciación celular y células madre", "18 min", "La diferenciación es el proceso por el cual una célula adquiere características estructurales y funcionales especializadas. Aunque muchas células somáticas comparten el mismo genoma, expresan conjuntos distintos de genes por regulación transcripcional, epigenética y señalización. Las células madre se definen por capacidad de autorrenovación y diferenciación; su potencial varía desde totipotencia y pluripotencia hasta multipotencia y unipotencia.\n\nEl nicho celular aporta señales, matriz y contactos que regulan el destino de células madre. La plasticidad celular puede ser fisiológica durante reparación o inducida en condiciones experimentales.", "La comprensión de células madre es fundamental para estudiar hematopoyesis, renovación epitelial, reparación tisular y terapias regenerativas. Las aplicaciones clínicas requieren evaluación de seguridad, eficacia y control de diferenciación.", "¿Qué dos propiedades caracterizan a una célula madre?", listOf("Autorrenovación y capacidad de diferenciación", "Solo contracción", "Ausencia de ADN", "Incapacidad de dividirse"), 0, "Las células madre pueden autorrenovarse y generar uno o más tipos celulares especializados."),
        Lesson("Comunicación intercelular y homeostasis", "17 min", "La comunicación celular coordina respuestas dentro de tejidos y órganos. Puede ser endocrina, paracrina, autocrina, sináptica o dependiente de contacto. Las señales químicas se integran con estímulos mecánicos y eléctricos. La respuesta depende de receptores, vías intracelulares y estado fisiológico de la célula.\n\nLa homeostasis emerge de redes de retroalimentación que mantienen variables dentro de rangos compatibles con la función. La señalización no actúa de forma lineal: existen amplificación, convergencia, divergencia, adaptación y desensibilización.", "La resistencia a insulina ilustra cómo una alteración en la señalización puede afectar metabolismo sistémico. La comunicación neuroendocrina coordina respuestas a cambios internos y ambientales.", "¿Qué tipo de señalización actúa sobre células cercanas?", listOf("Paracrina", "Endocrina exclusivamente", "Intracrina exclusivamente", "Genómica"), 0, "La señalización paracrina utiliza mediadores locales que actúan sobre células próximas.")
    )),
    UnitLevel("Métodos de estudio celular", "Herramientas para investigar y diagnosticar", listOf(
        Lesson("Microscopía y fraccionamiento celular", "17 min", "La microscopía óptica permite observar células y tejidos mediante luz visible; la resolución depende de longitud de onda y apertura numérica. La fluorescencia utiliza fluoróforos para localizar moléculas; la microscopía confocal reduce señal fuera de foco y permite reconstrucciones ópticas. La microscopía electrónica ofrece mayor resolución para ultraestructura, aunque requiere preparación especializada.\n\nEl fraccionamiento celular separa componentes mediante homogeneización y centrifugación diferencial o en gradiente de densidad. La pureza de cada fracción debe verificarse con marcadores específicos.", "La histopatología combina preparación tisular, tinciones y microscopía para identificar patrones de lesión. Las técnicas de inmunomarcación permiten localizar proteínas específicas.", "¿Qué técnica permite localizar una proteína mediante anticuerpo marcado?", listOf("Inmunofluorescencia", "Centrifugación simple", "Electrocardiografía", "Espirometría"), 0, "La inmunofluorescencia emplea anticuerpos asociados a fluoróforos para detectar antígenos en células o tejidos."),
        Lesson("Biología molecular aplicada", "20 min", "La PCR amplifica regiones definidas de ADN mediante ciclos de desnaturalización, alineamiento de cebadores y extensión por una ADN polimerasa termoestable. La RT-PCR incorpora una etapa de transcripción reversa para analizar ARN; la PCR cuantitativa permite estimar cantidad relativa o absoluta de material genético según diseño y calibración.\n\nLa electroforesis separa ácidos nucleicos o proteínas según propiedades como tamaño y carga. La secuenciación determina el orden de nucleótidos y permite identificar variantes. La interpretación requiere controles, calidad de muestra, sensibilidad, especificidad y contexto clínico.", "Las pruebas moleculares se utilizan en diagnóstico de infecciones, identificación de variantes genéticas y medicina de precisión. Un resultado debe interpretarse según probabilidad preprueba y desempeño analítico.", "¿Cuál es la función de los cebadores en PCR?", listOf("Delimitar la región que se amplifica", "Degradar proteínas", "Producir ATP", "Teñir cromosomas"), 0, "Los cebadores se unen a secuencias complementarias y proporcionan el extremo 3’-OH desde el que la polimerasa extiende la nueva cadena.")
    ))
)

@Composable
fun MedicinaQuestApp(prefs: android.content.SharedPreferences) {
    var tab by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Lesson?>(null) }
    var completed by remember { mutableStateOf(prefs.getStringSet("done", emptySet())?.toSet() ?: emptySet()) }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var answer by remember { mutableIntStateOf(-1) }
    var showResult by remember { mutableStateOf(false) }
    val total = levels.sumOf { it.lessons.size }
    val doneCount = completed.size
    

    MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal, background = Pale, surface = Color.White)) {
        Scaffold(containerColor = Pale, bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = tab == 0, onClick = { selected = null; tab = 0 }, icon = { Icon(Icons.Default.Route, null) }, label = { Text("Ruta") })
                NavigationBarItem(selected = tab == 1, onClick = { selected = null; tab = 1 }, icon = { Icon(Icons.Default.MenuBook, null) }, label = { Text("Biblioteca") })
                NavigationBarItem(selected = tab == 2, onClick = { selected = null; tab = 2 }, icon = { Icon(Icons.Default.EmojiEvents, null) }, label = { Text("Progreso") })
            }
        }) { padding ->
            if (selected != null) {
                LessonScreen(selected!!, completed.contains(selected!!.title), answer, showResult,
                    onAnswer = { answer = it; showResult = false },
                    onCheck = { showResult = true },
                    onComplete = {
                        if (!completed.contains(selected!!.title)) {
                            completed = completed + selected!!.title
                            xp += 20
                            prefs.edit().putStringSet("done", completed).putInt("xp", xp).apply()
                        }
                        selected = null; answer = -1; showResult = false
                    }, onBack = { selected = null; answer = -1; showResult = false }, modifier = Modifier.padding(padding))
            } else when (tab) {
                0 -> RouteScreen(completed, xp, onOpen = { selected = it; answer = -1; showResult = false }, modifier = Modifier.padding(padding))
                1 -> LibraryScreen(onOpen = { selected = it; answer = -1; showResult = false }, modifier = Modifier.padding(padding))
                else -> ProgressScreen(doneCount, total, xp, completed, modifier = Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun Header() {
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) { Text("MEDICINA QUEST", color = Navy, fontWeight = FontWeight.Black, letterSpacing = 1.4.sp, fontSize = 18.sp); Text("Aprende. Practica. Domina.", color = Color.Gray, fontSize = 11.sp) }
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(Color.White).padding(horizontal = 12.dp, vertical = 8.dp)) { Icon(Icons.Default.LocalFireDepartment, null, tint = Gold); Spacer(Modifier.width(4.dp)); Text("XP", color = Navy, fontWeight = FontWeight.Bold) }
    }
}

@Composable
fun MascotCard(xp: Int) {
    Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("¡Hola, estudiante!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                Spacer(Modifier.height(5.dp)); Text("Soy Nilo. Vamos a conquistar la biología celular, un nivel a la vez.", color = Color(0xFFDCE8F0), fontSize = 13.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(10.dp)); Text("$xp XP acumulados", color = Gold, fontWeight = FontWeight.Bold)
            }
            Image(painterResource(R.drawable.quest_axolotl), contentDescription = "Nilo, mascota de Medicina Quest", modifier = Modifier.size(118.dp))
        }
    }
}

@Composable
fun RouteScreen(completed: Set<String>, xp: Int, onOpen: (Lesson) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
        item { Header() }
        item { Column(Modifier.padding(horizontal = 16.dp)) { MascotCard(xp); Spacer(Modifier.height(18.dp)); Text("Tu ruta de aprendizaje", color = Navy, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text("Completa las lecciones para desbloquear nuevos tramos.", color = Color.Gray, fontSize = 13.sp) } }
        levels.forEachIndexed { index, level ->
            item {
                val unlocked = index == 0 || levels.take(index).all { prior -> prior.lessons.all { completed.contains(it.title) } }
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 9.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).clip(CircleShape).background(if (unlocked) Teal else Color(0xFFD8E0E6)), contentAlignment = Alignment.Center) { Icon(if (unlocked) Icons.Default.Biotech else Icons.Default.Lock, null, tint = if (unlocked) Color.White else Color.Gray) }
                        Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text("NIVEL ${index + 1}", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp); Text(level.title, color = Navy, fontWeight = FontWeight.Bold, fontSize = 16.sp); Text(level.subtitle, color = Color.Gray, fontSize = 12.sp) }
                        Text("${level.lessons.count { completed.contains(it.title) }}/${level.lessons.size}", color = Color.Gray, fontSize = 12.sp)
                    }
                    level.lessons.forEachIndexed { lessonIndex, lesson ->
                        val lessonUnlocked = unlocked && (lessonIndex == 0 || completed.contains(level.lessons[lessonIndex - 1].title))
                        Row(Modifier.fillMaxWidth().padding(start = 21.dp).height(65.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.width(2.dp).fillMaxHeight().background(Color(0xFFD9E4EA)))
                            Spacer(Modifier.width(17.dp))
                            Box(Modifier.size(42.dp).clip(CircleShape).background(when { completed.contains(lesson.title) -> Gold; lessonUnlocked -> Color.White; else -> Color(0xFFE4E9ED) }).clickable(enabled = lessonUnlocked) { onOpen(lesson) }, contentAlignment = Alignment.Center) {
                                Icon(when { completed.contains(lesson.title) -> Icons.Default.Check; lessonUnlocked -> Icons.Default.PlayArrow; else -> Icons.Default.Lock }, null, tint = if (lessonUnlocked || completed.contains(lesson.title)) Navy else Color.Gray)
                            }
                            Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(lesson.title, color = if (lessonUnlocked) Ink else Color.Gray, fontWeight = FontWeight.SemiBold, fontSize = 13.sp); Text(lesson.duration, color = Color.Gray, fontSize = 11.sp) }
                            if (completed.contains(lesson.title)) Icon(Icons.Default.CheckCircle, null, tint = Teal)
                        }
                    }
                }
            }
        }
        item { Text("Contenido académico demostrativo. Pendiente de homologación con el programa oficial de la UCS.", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(18.dp)) }
    }
}

@Composable
fun LessonScreen(lesson: Lesson, done: Boolean, answer: Int, showResult: Boolean, onAnswer: (Int) -> Unit, onCheck: () -> Unit, onComplete: () -> Unit, onBack: () -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp)) {
        item { Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Navy) }; Text("LECCIÓN", color = Teal, fontWeight = FontWeight.Bold, letterSpacing = 1.sp) } }
        item { Text(lesson.title, color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp); Text("Biología Celular y Molecular · ${lesson.duration}", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp)) }
        item { Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) { Column(Modifier.padding(18.dp)) { Text("EXPLICACIÓN", color = Teal, fontWeight = FontWeight.Bold, fontSize = 11.sp, letterSpacing = 1.sp); Spacer(Modifier.height(10.dp)); Text(lesson.body, color = Ink, fontSize = 15.sp, lineHeight = 23.sp) } } }
        item { Spacer(Modifier.height(14.dp)); Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5F7)), shape = RoundedCornerShape(18.dp)) { Column(Modifier.padding(17.dp)) { Text("CORRELACIÓN MÉDICA", color = Navy, fontWeight = FontWeight.Bold, fontSize = 12.sp); Spacer(Modifier.height(7.dp)); Text(lesson.clinical, color = Ink, fontSize = 14.sp, lineHeight = 21.sp) } } }
        item { Spacer(Modifier.height(20.dp)); Text("Comprueba lo aprendido", color = Navy, fontSize = 19.sp, fontWeight = FontWeight.Bold); Text(lesson.question, color = Ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 12.dp)) }
        items(lesson.options.size) { i ->
            val selected = answer == i
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onAnswer(i) }, colors = CardDefaults.cardColors(containerColor = if (selected) Color(0xFFDDF4F5) else Color.White), shape = RoundedCornerShape(14.dp), border = if (selected) androidx.compose.foundation.BorderStroke(1.dp, Teal) else null) { Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) { Text("${'A' + i}.", color = Teal, fontWeight = FontWeight.Bold); Spacer(Modifier.width(10.dp)); Text(lesson.options[i], color = Ink, fontSize = 14.sp) } }
        }
        item { Spacer(Modifier.height(10.dp)); Button(onClick = onCheck, enabled = answer >= 0, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Navy)) { Text("Comprobar respuesta") } }
        if (showResult) item {
            val correct = answer == lesson.correct
            Card(Modifier.fillMaxWidth().padding(top = 10.dp), colors = CardDefaults.cardColors(containerColor = if (correct) Color(0xFFE5F5EE) else Color(0xFFFFF1E9))) { Column(Modifier.padding(15.dp)) { Text(if (correct) "¡Correcto!" else "Revisemos el concepto", fontWeight = FontWeight.Bold, color = if (correct) Color(0xFF176B4A) else Color(0xFF9A4D20)); Spacer(Modifier.height(6.dp)); Text(lesson.explanation, color = Ink, fontSize = 13.sp, lineHeight = 19.sp); Spacer(Modifier.height(12.dp)); Button(onClick = { if (correct || done) onComplete() else onBack() }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Teal)) { Text(if (done || !correct) "Volver a la ruta" else "Completar lección · +20 XP") } } }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}

@Composable
fun LibraryScreen(onOpen: (Lesson) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp)) {
        item { Header(); Text("Biblioteca", color = Navy, fontWeight = FontWeight.Bold, fontSize = 25.sp); Text("Consulta las lecciones disponibles.", color = Color.Gray, fontSize = 13.sp, modifier = Modifier.padding(bottom = 12.dp)) }
        levels.forEach { level -> item { Text(level.title, color = Teal, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp, bottom = 5.dp)) }; items(level.lessons.size) { i -> ListItem(headlineContent = { Text(level.lessons[i].title, color = Navy, fontWeight = FontWeight.SemiBold) }, supportingContent = { Text(level.lessons[i].duration) }, leadingContent = { Icon(Icons.Default.MenuBook, null, tint = Teal) }, trailingContent = { Icon(Icons.Default.ChevronRight, null) }, modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable { onOpen(level.lessons[i]) }) } }
    }
}

@Composable
fun ProgressScreen(done: Int, total: Int, xp: Int, completed: Set<String>, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Header(); Text("Tu progreso", color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold); Text("Cada lección suma conocimiento.", color = Color.Gray, fontSize = 13.sp); Spacer(Modifier.height(20.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(22.dp)) { Column(Modifier.padding(20.dp)) { Text("EXPERIENCIA ACUMULADA", color = Color(0xFFB9D4E2), fontSize = 11.sp, fontWeight = FontWeight.Bold); Text("$xp XP", color = Gold, fontSize = 34.sp, fontWeight = FontWeight.Black); Text("Nivel de explorador ${xp / 100 + 1}", color = Color.White) } }
        Spacer(Modifier.height(18.dp)); Text("Avance de la materia", color = Navy, fontWeight = FontWeight.Bold); Spacer(Modifier.height(8.dp)); LinearProgressIndicator(progress = { if (total == 0) 0f else done.toFloat() / total }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(CircleShape), color = Teal, trackColor = Color(0xFFDDE5EA)); Text("$done de $total lecciones completadas · ${if (total == 0) 0 else done * 100 / total}%", color = Color.Gray, fontSize = 13.sp, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(22.dp)); Text("Logros", color = Navy, fontWeight = FontWeight.Bold, fontSize = 18.sp); Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.EmojiEvents, null, tint = Gold, modifier = Modifier.size(32.dp)); Spacer(Modifier.width(12.dp)); Column { Text("Primeros pasos", color = Navy, fontWeight = FontWeight.Bold); Text(if (done > 0) "Logro desbloqueado" else "Completa tu primera lección", color = Color.Gray, fontSize = 12.sp) } }
        Spacer(Modifier.height(12.dp)); Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.MilitaryTech, null, tint = Teal, modifier = Modifier.size(32.dp)); Spacer(Modifier.width(12.dp)); Column { Text("Explorador celular", color = Navy, fontWeight = FontWeight.Bold); Text(if (done >= 5) "Logro desbloqueado" else "Completa cinco lecciones", color = Color.Gray, fontSize = 12.sp) } }
    }
}
