# Computer Pioneers – Android App

Aplicativo Android nativo desenvolvido em Kotlin com os seguintes requisitos:

## ✅ Funcionalidades

1. **Lista de Pioneiros da Computação** (com mulheres representadas!)
   - Ada Lovelace ♀ — Primeira programadora da história
   - Alan Turing ♂ — Pai da computação moderna
   - Grace Hopper ♀ — Criadora do primeiro compilador
   - Charles Babbage ♂ — Inventor do computador mecânico
   - Katherine Johnson ♀ — Matemática da NASA / Apollo 11
   - Dennis Ritchie ♂ — Criador da linguagem C e Unix
   - Hedy Lamarr ♀ — Inventora do Wi-Fi e Bluetooth
   - Linus Torvalds ♂ — Criador do kernel Linux
   - Margaret Hamilton ♀ — Software do Apollo 11
   - John von Neumann ♂ — Arquitetura de computadores
   - Radia Perlman ♀ — Mãe da internet (STP)
   - Tim Berners-Lee ♂ — Inventor da World Wide Web

2. **Nomes centralizados verticalmente na tela e alinhados à direita**
   - Cada card tem o nome e anos alinhados à direita (`gravity="end"`)
   - A lista fica no centro da tela via ScrollView + LinearLayout

3. **TextField + OutlinedTextField com valores duplicados**
   - `TextWatcher` em ambos os campos sincroniza em tempo real
   - Flag `isSyncing` evita loop infinito

## 🛠 Tecnologias
- Kotlin
- Material Design 3
- RecyclerView + ViewBinding
- TextInputLayout (Filled + Outlined)

## 🚀 Como abrir no Android Studio

1. Clone o repositório ou baixe o ZIP e extraia
2. Abra o Android Studio
3. `File → Open` → selecione a pasta `ComputerPioneers`
4. Aguarde o Gradle sincronizar
5. Conecte seu dispositivo ou inicie um emulador
6. Clique em **Run ▶**

## 📋 Requisitos
- Android Studio Hedgehog (2023.1.1) ou superior
- Gradle 8.2
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Kotlin 1.9.0

## 📁 Estrutura do Projeto
```
app/src/main/
├── java/com/example/computerpioneers/
│   ├── MainActivity.kt        # Activity principal + sincronização dos campos
│   ├── Pioneer.kt             # Data class do modelo
│   └── PioneerAdapter.kt      # Adapter do RecyclerView
└── res/
    ├── layout/
    │   ├── activity_main.xml  # Layout principal (ScrollView + RecyclerView + TextFields)
    │   └── item_pioneer.xml   # Item da lista (nomes alinhados à direita)
    └── values/
        ├── colors.xml         # Paleta dark theme
        ├── strings.xml
        └── themes.xml
```
