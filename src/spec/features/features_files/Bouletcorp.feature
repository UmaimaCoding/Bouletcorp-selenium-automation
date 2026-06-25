Feature: Vérification de la page À propos

  @bouletcorp
  Scenario: Ouvrir la page A propos et consulter les widgets sociaux

    Given je suis sur le site Bouletcorp
    When je clique sur le menu A propos
    Then la page A propos est affichee
    And les widgets Twitch Mastodon et Instagram sont affiches