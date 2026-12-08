uniffi::setup_scaffolding!();

#[derive(uniffi::Record)]
pub struct TrackInput {
    pub title: String,
    pub artist: String,
    pub album: Option<String>,
}

#[derive(Debug, thiserror::Error, uniffi::Error)]
pub enum TrackValidationError {
    #[error("Track title must not be empty")]
    EmptyTitle,
    #[error("Track artist must not be empty")]
    EmptyArtist,
}

#[uniffi::export]
pub fn normalize_track(input: TrackInput) -> Result<TrackInput, TrackValidationError> {
    if input.title.trim().is_empty() {
        return Err(TrackValidationError::EmptyTitle);
    }
    if input.artist.trim().is_empty() {
        return Err(TrackValidationError::EmptyArtist);
    }
    Ok(TrackInput {
        title: input.title.trim().to_owned(),
        artist: input.artist.trim().to_owned(),
        album: input
            .album
            .map(|value| value.trim().to_owned())
            .filter(|value| !value.is_empty()),
    })
}
