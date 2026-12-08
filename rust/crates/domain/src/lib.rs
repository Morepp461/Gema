//! Deterministic domain primitives for Gema. No Android APIs, network, or database access.

use thiserror::Error;

#[derive(Debug, Clone, PartialEq, Eq)]
pub struct TrackMetadata {
    pub title: String,
    pub artist: String,
    pub album: Option<String>,
}

#[derive(Debug, Error, PartialEq, Eq)]
pub enum DomainError {
    #[error("track title must not be empty")]
    EmptyTitle,
    #[error("track artist must not be empty")]
    EmptyArtist,
}

impl TrackMetadata {
    pub fn validate(self) -> Result<Self, DomainError> {
        if self.title.trim().is_empty() {
            return Err(DomainError::EmptyTitle);
        }
        if self.artist.trim().is_empty() {
            return Err(DomainError::EmptyArtist);
        }
        Ok(Self {
            title: self.title.trim().to_owned(),
            artist: self.artist.trim().to_owned(),
            album: self
                .album
                .map(|value| value.trim().to_owned())
                .filter(|value| !value.is_empty()),
        })
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn metadata_is_normalized() {
        let track = TrackMetadata {
            title: "  Song  ".into(),
            artist: " Artist ".into(),
            album: Some(" Album ".into()),
        }
        .validate()
        .unwrap();
        assert_eq!(track.title, "Song");
        assert_eq!(track.artist, "Artist");
        assert_eq!(track.album.as_deref(), Some("Album"));
    }

    #[test]
    fn empty_title_is_rejected() {
        let result = TrackMetadata {
            title: " ".into(),
            artist: "Artist".into(),
            album: None,
        }
        .validate();
        assert_eq!(result, Err(DomainError::EmptyTitle));
    }
}
