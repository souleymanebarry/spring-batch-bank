🚀 Objectif optimisation (x3 à x10)

On veut :

✔ réduire les aller-retours SQL
✔ utiliser JDBC batching réel
✔ limiter le flush Hibernate
✔ éviter la surcharge persistence context

💡 OPTIMISATION 2 — activer Hibernate batch réel

spring:
jpa:
properties:
hibernate:
jdbc:
batch_size: 50
order_inserts: true
order_updates: true

👉 SUPER important

💡 OPTIMISATION 3 — vider le persistence context

Le vrai boost vient ici.
private final EntityManager entityManager;

        entityManager.flush();
        entityManager.clear();



👉 batch_size: 50 signifie :

🧠 Combien d’INSERT sont groupés ?

➡️ Hibernate enverra jusqu’à 50 INSERT SQL dans un seul round-trip JDBC.

📦 Concrètement

Si tu fais un chunk de 100 éléments :

Hibernate va découper comme ça :
Batch 1 → 50 INSERT groupés
Batch 2 → 50 INSERT groupés

👉 Donc :

100 lignes
= 2 requêtes SQL envoyées à la base
(au lieu de 100 requêtes individuelles)

🚀 Rôle de order_inserts: true

Ça permet à Hibernate de :

regrouper les INSERT du même type ensemble
optimiser l’ordre pour améliorer le batching
éviter les ruptures de batch

👉 Sans ça, le batching est moins efficace.

🧠 Résumé simple

Avec :

batch_size: 50

👉 Hibernate fait :

Max 50 INSERT par requête JDBC
