# MOBI BOOST v1.0 — projeto Android

## O que já funciona
- Interface escura em português.
- Leitura de RAM disponível/total e armazenamento livre/total pelo Android.
- Diagnóstico automático seguro (atualiza os dados; não encerra outros aplicativos).
- Benchmark local repetível dentro do app.
- Registro manual de testes do Minecraft e histórico local.

## Limitações importantes
- O benchmark é uma tarefa executada dentro do app. Ele não mede FPS do Minecraft.
- O app não consegue fechar outros apps, limpar a RAM do sistema, alterar frequência do processador ou limpar dados/cache privado do Minecraft sem permissões especiais.
- O diagnóstico de temperatura e FPS em outros apps não está incluído nesta primeira versão.
- Resultados variam com temperatura, bateria e processos em segundo plano.

## Como gerar o APK sem computador (usando GitHub pelo navegador)
1. Crie uma conta no GitHub, com ajuda de um responsável se necessário.
2. Crie um repositório novo chamado `mobi-boost`.
3. Envie todos os arquivos e pastas deste projeto para o repositório, mantendo a estrutura.
4. Abra a aba **Actions** do repositório.
5. Se aparecer, confirme **I understand my workflows, go ahead and enable them**.
6. Abra o workflow **Build MOBI BOOST APK** e toque em **Run workflow**.
7. Aguarde terminar. Abra a execução concluída e baixe o artefato `mobi-boost-debug`.
8. Extraia o ZIP baixado. Dentro estará `app-debug.apk`.
9. Abra o APK no Moto G06. O Android poderá pedir autorização para instalar apps dessa fonte. Faça isso somente se tiver certeza de que está instalando o arquivo gerado pelo seu próprio repositório.

## Como testar
1. Abra MOBI BOOST e confira se modelo, RAM e armazenamento aparecem.
2. Toque em **OTIMIZAR AGORA** e veja o diagnóstico.
3. Execute o benchmark três vezes em condições parecidas e anote os resultados.
4. No Minecraft, repita o mesmo percurso até a mansão, com a mesma distância de renderização e configurações.
5. Registre o tempo e se o jogo fechou na aba Minecraft.
6. Compare os registros. Não compare sessões com condições muito diferentes.

Este é um projeto-fonte inicial. Ele ainda não é um APK compilado/assinado para distribuição.
