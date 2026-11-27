final String folderName = "Tools"
final String folderDescription = "Folder for miscellaneous tools." 
final String cloneRepositoryDescription = "Git URL of the repository to clone"
final String githubNameDescription = 'GitHub repository owner/repo_name (e.g.: "EpitechIT31000/chocolatine")'
final String displayNameDescription = "Display name for the job"

final String seedJob = '''
  freeStyleJob(DISPLAY_NAME) {
    wrappers {
      preBuildCleanup()
    }
    properties {
      githubProjectUrl(GITHUB_NAME)
    }
    scm {
      git {
        remote {
          url("https://github.com/${GITHUB_NAME}")
        }
        branches("master", "main")
      }
    }
    triggers {
      scm('* * * * *')
    }
    steps {
      shell("make fclean")
      shell("make")
      shell("make tests_run")
      shell("make clean")
    }
  }
'''

folder(folderName) {
  description(folderDescription)
}

freeStyleJob("${folderName}/clone-repository") {
  parameters {
    stringParam('GIT_REPOSITORY_URL', '', cloneRepositoryDescription)
  }
  wrappers {
    preBuildCleanup()
  }
  steps {
    shell('git clone $GIT_REPOSITORY_URL')
  }
}

freeStyleJob("${folderName}/clone-private-repository") {
  parameters {
    stringParam('GIT_REPOSITORY_URL', '', cloneRepositoryDescription)
  }
  wrappers {
    preBuildCleanup()
  }
  scm {
    git {
      remote {
        url('$GIT_REPOSITORY_URL')
        credentials('jenkins-private-repos')
      }
      branch('main')
    }
  }
}

freeStyleJob("${folderName}/SEED") {
  parameters {
    stringParam('GITHUB_NAME', '', githubNameDescription)
    stringParam('DISPLAY_NAME', '', displayNameDescription)
  }
  steps {
    dsl {
      text(seedJob)
    }
  }
}
