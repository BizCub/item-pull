multiloader {
    setMREnvironment(mrEnvs.serverOnly)
    setCFEnvironment(cfEnvs.server)

    configureLoaders {
        addDependency(
            dependency = getSimpleConfigLibDep(),
            isPublishDepEnabled = true
        )

        if (isFabric) {
            addDependency(
                dependency = getModMenuDep(),
                isPublishDepEnabled = true
            )
        }
    }
}
