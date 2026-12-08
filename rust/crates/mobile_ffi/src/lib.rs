uniffi::setup_scaffolding!();

#[derive(Debug, uniffi::Record)]
pub struct TrackInput {
    pub title: String,
    pub artist: String,
    pub album: Option<String>,
}

#[derive(Debug, thiserror::Error, uniffi::Error, PartialEq, Eq)]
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

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn exported_operation_normalizes_metadata() {
        let output = normalize_track(TrackInput {
            title: "  Song ".into(),
            artist: " Artist  ".into(),
            album: Some(" Album ".into()),
        })
        .unwrap();
        assert_eq!(output.title, "Song");
        assert_eq!(output.artist, "Artist");
        assert_eq!(output.album.as_deref(), Some("Album"));
    }

    #[test]
    fn exported_operation_returns_typed_validation_error() {
        let error = normalize_track(TrackInput {
            title: " ".into(),
            artist: "Artist".into(),
            album: None,
        })
        .unwrap_err();
        assert_eq!(error, TrackValidationError::EmptyTitle);
    }
}
