Feature: Verfication de la page A propos 
@apropos
Scenario:Verfication de la page A propos et affichage des widgets
Given Jouvre le site Bouletcorp
When je clique sur Apropos
Then je vois la page change et les widgets saffiche 
